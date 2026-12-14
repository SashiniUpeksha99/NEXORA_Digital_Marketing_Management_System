package lk.ijse.nexora.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import lk.ijse.nexora.model.core.AppContext;
import lk.ijse.nexora.model.core.Backend;
import lk.ijse.nexora.model.core.Schema;

import java.math.BigDecimal;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.ResourceBundle;

public class DatabaseOverviewController implements Initializable {
    @FXML private VBox root;
    @FXML private Label heading;
    @FXML private Label roleLine;
    @FXML private TilePane cards;
    @FXML private TilePane trendCharts;
    @FXML private VBox statusChart;
    @FXML private Label emptyCampaignLabel;
    @FXML private Label chartTotal;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        DataWorkspaceController.style(root);
        var backend=AppContext.backend();
        var session=AppContext.session();
        var profile=backend.profile(session);
        heading.setText("Welcome, "+profile.get("username"));
        roleLine.setText(profile.get("role")+" · Connected to "+AppContext.database().displayName());
        cards.setMaxWidth(Double.MAX_VALUE);
        trendCharts.setMaxWidth(Double.MAX_VALUE);
        cards.widthProperty().addListener((observable,oldWidth,newWidth)->resizeCards(newWidth.doubleValue()));
        trendCharts.widthProperty().addListener((observable,oldWidth,newWidth)->resizeCharts(newWidth.doubleValue()));
        for(String module:List.of("Client","Campaign","Project","Task","Content","Design","Invoice","Notification")) {
            int count=backend.list(session,module).size();
            VBox card=new VBox(5);
            card.setAlignment(javafx.geometry.Pos.CENTER);
            Label name=new Label(Schema.entity(module).label());
            name.getStyleClass().add("workspace-metric-name");
            Label number=new Label(Integer.toString(count));
            number.getStyleClass().add("workspace-metric-count");
            Label caption=new Label(count==1?"accessible record":"accessible records");
            caption.getStyleClass().add("workspace-metric-caption");
            card.getChildren().addAll(name,number,caption);
            card.setMinHeight(142);
            card.setPrefSize(300,142);
            card.getStyleClass().addAll("workspace-summary-card","metric-"+module.toLowerCase());
            cards.getChildren().add(card);
        }
        String role=profile.get("role").toString();
        if(role.equals("ADMIN") || role.equals("MANAGER"))addTrendCharts(backend,session);
        else {trendCharts.setVisible(false);trendCharts.setManaged(false);}
        var campaigns = backend.list(session, "Campaign");
        var counts = new java.util.LinkedHashMap<String, Integer>();
        for (var campaign : campaigns) {
            String status = String.valueOf(campaign.get("status"));
            counts.merge(status, 1, Integer::sum);
        }
        int total=campaigns.size();
        emptyCampaignLabel.setVisible(total==0);
        emptyCampaignLabel.setManaged(total==0);
        statusChart.setVisible(total>0);
        statusChart.setManaged(total>0);
        chartTotal.setText(total+" "+(total==1?"campaign":"campaigns")+" across "+counts.size()+
                (counts.size()==1?" status":" statuses"));
        String[] colors={"#2563eb","#16a34a","#f59e0b","#8b5cf6","#ef4444","#0891b2"};
        int index=0;
        for(var entry:counts.entrySet()) {
            String color=colors[index++%colors.length];
            double share=entry.getValue()/(double)total;
            Label name=new Label(entry.getKey());name.getStyleClass().add("workspace-bar-name");name.setPrefWidth(120);
            Label value=new Label(entry.getValue()+"  ·  "+Math.round(share*100)+"%");
            value.getStyleClass().add("workspace-bar-value");value.setPrefWidth(85);
            Region fill=new Region();fill.setStyle("-fx-background-color: "+color+"; -fx-background-radius: 8;");
            fill.setMaxWidth(Region.USE_PREF_SIZE);fill.setPrefHeight(16);
            StackPane track=new StackPane(fill);track.getStyleClass().add("workspace-bar-track");
            track.setPrefHeight(16);track.setMaxWidth(Double.MAX_VALUE);
            StackPane.setAlignment(fill,javafx.geometry.Pos.CENTER_LEFT);
            fill.prefWidthProperty().bind(track.widthProperty().multiply(share));
            HBox row=new HBox(14,name,track,value);row.setAlignment(javafx.geometry.Pos.CENTER_LEFT);
            HBox.setHgrow(track,Priority.ALWAYS);
            statusChart.getChildren().add(row);
        }
    }

    private void resizeCards(double width) {
        if(width<=0)return;
        int columns=width>=1100?4:width>=800?3:width>=540?2:1;
        cards.setPrefColumns(columns);
        cards.setPrefTileWidth((width-(columns-1)*16-8)/columns);
    }

    private void resizeCharts(double width) {
        if(width<=0)return;
        int columns=width>=760?2:1;
        trendCharts.setPrefColumns(columns);
        trendCharts.setPrefTileWidth((width-(columns-1)*16-8)/columns);
    }

    private void addTrendCharts(Backend backend,Backend.Session session) {
        YearMonth first=YearMonth.now().minusMonths(5);
        Map<YearMonth,BigDecimal> revenue=new LinkedHashMap<>();
        Map<YearMonth,Long> conversions=new LinkedHashMap<>();
        for(int i=0;i<6;i++) {
            YearMonth month=first.plusMonths(i);
            revenue.put(month,BigDecimal.ZERO);
            conversions.put(month,0L);
        }
        int paymentsInRange=0;
        for(var payment:backend.list(session,"Payment")) {
            YearMonth month=monthOf(payment.get("paid_at"));
            if(revenue.containsKey(month)) {
                paymentsInRange++;
                BigDecimal amount=new BigDecimal(payment.get("amount").toString());
                if("REFUND".equals(payment.get("type")))amount=amount.negate();
                revenue.merge(month,amount,BigDecimal::add);
            }
        }
        int reportsInRange=0;
        for(var report:backend.list(session,"CampaignReport")) {
            YearMonth month=monthOf(report.get("period_end"));
            if(conversions.containsKey(month)) {
                reportsInRange++;
                conversions.merge(month,((Number)report.get("conversions")).longValue(),Long::sum);
            }
        }
        DateTimeFormatter monthFormat=DateTimeFormatter.ofPattern("MMM",Locale.ENGLISH);
        CategoryAxis revenueMonths=new CategoryAxis();
        NumberAxis revenueAmount=new NumberAxis();
        revenueAmount.setForceZeroInRange(true);
        LineChart<String,Number> revenueChart=new LineChart<>(revenueMonths,revenueAmount);
        revenueChart.getStyleClass().add("workspace-revenue-chart");
        revenueChart.setAnimated(false);revenueChart.setLegendVisible(false);revenueChart.setCreateSymbols(true);
        XYChart.Series<String,Number> revenueSeries=new XYChart.Series<>();
        revenue.forEach((month,value)->revenueSeries.getData().add(new XYChart.Data<>(month.format(monthFormat),value.doubleValue())));
        revenueChart.getData().add(revenueSeries);
        CategoryAxis campaignMonths=new CategoryAxis();
        NumberAxis conversionCount=new NumberAxis();
        conversionCount.setForceZeroInRange(true);
        BarChart<String,Number> campaignChart=new BarChart<>(campaignMonths,conversionCount);
        campaignChart.getStyleClass().add("workspace-campaign-chart");
        campaignChart.setAnimated(false);campaignChart.setLegendVisible(false);campaignChart.setCategoryGap(10);
        XYChart.Series<String,Number> campaignSeries=new XYChart.Series<>();
        conversions.forEach((month,value)->campaignSeries.getData().add(new XYChart.Data<>(month.format(monthFormat),value)));
        campaignChart.getData().add(campaignSeries);
        trendCharts.getChildren().addAll(chartCard("Agency revenue trend",paymentsInRange==0?"No accessible payments in the last six months":"Last six months · LKR received",revenueChart),
                chartCard("Campaign performance",reportsInRange==0?"No campaign reports in the last six months":"Last six months · recorded conversions",campaignChart));
    }

    private VBox chartCard(String title,String subtitle,XYChart<String,Number> chart) {
        Label heading=new Label(title);heading.getStyleClass().add("workspace-section-title");
        Label description=new Label(subtitle);description.getStyleClass().add("workspace-database-info");
        chart.setPrefHeight(235);chart.setMinHeight(200);chart.setMinWidth(0);
        VBox card=new VBox(4,heading,description,chart);
        card.getStyleClass().add("workspace-chart-card");
        card.setMinWidth(0);card.setPrefHeight(300);
        card.setPadding(new javafx.geometry.Insets(18));
        VBox.setVgrow(chart,Priority.ALWAYS);
        return card;
    }

    private YearMonth monthOf(Object value) {
        if(value instanceof LocalDate date)return YearMonth.from(date);
        if(value instanceof LocalDateTime dateTime)return YearMonth.from(dateTime);
        if(value==null)return null;
        try{return YearMonth.from(LocalDate.parse(value.toString().substring(0,10)));}
        catch(RuntimeException ignored){return null;}
    }

    @FXML
    private void changePasswordOnAction(ActionEvent event) {
        DataWorkspaceController.attempt(()->{
            Optional<String> old=DataWorkspaceController.password("Current password");
            if(old.isEmpty())return;
            Optional<String> next=DataWorkspaceController.password("New password");
            if(next.isEmpty())return;
            AppContext.backend().changePassword(AppContext.session(),old.get(),next.get());
            DataWorkspaceController.message("Password changed.");
        });
    }

}
