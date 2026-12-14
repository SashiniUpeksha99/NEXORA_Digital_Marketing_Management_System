-- NEXORA full MySQL schema for a new, empty nexora_db.

CREATE DATABASE IF NOT EXISTS `nexora_db` CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `nexora_db`;
SET default_storage_engine = InnoDB;
CREATE TABLE IF NOT EXISTS `NexoraMigration` (
    `version` INT PRIMARY KEY,
    `applied_at` TIMESTAMP NOT NULL
);
-- User
CREATE TABLE IF NOT EXISTS `User` (
                                      `user_id` INT NOT NULL AUTO_INCREMENT,
                                      `username` VARCHAR(50) NOT NULL,
    `password_hash` VARCHAR(255) NOT NULL,
    `role` VARCHAR(30) NOT NULL,
    `email` VARCHAR(120) NULL,
    `phone` VARCHAR(20) NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`user_id`),
    UNIQUE KEY `uq_user_username` (`username`)
    );

-- SystemSetting
CREATE TABLE IF NOT EXISTS `SystemSetting` (
                                               `setting_key` VARCHAR(100) NOT NULL,
    `setting_value` VARCHAR(500) NOT NULL,
    `updated_by` INT NOT NULL,
    `updated_at` DATETIME NOT NULL,
    PRIMARY KEY (`setting_key`),
    CONSTRAINT `fk_systemsetting_updated_by` FOREIGN KEY (`updated_by`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Notification
CREATE TABLE IF NOT EXISTS `Notification` (
                                              `notification_id` INT NOT NULL AUTO_INCREMENT,
                                              `recipient_id` INT NOT NULL,
                                              `type` VARCHAR(50) NOT NULL,
    `message` TEXT NOT NULL,
    `channel` VARCHAR(30) NOT NULL,
    `delivery_status` VARCHAR(30) NOT NULL,
    `subject_type` VARCHAR(50) NULL,
    `subject_id` INT NULL,
    `created_at` DATETIME NOT NULL,
    `read_at` DATETIME NULL,
    PRIMARY KEY (`notification_id`),
    CONSTRAINT `fk_notification_recipient_id` FOREIGN KEY (`recipient_id`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- AuditLog
CREATE TABLE IF NOT EXISTS `AuditLog` (
                                          `audit_id` BIGINT NOT NULL AUTO_INCREMENT,
                                          `actor_id` INT NULL,
                                          `action` VARCHAR(100) NOT NULL,
    `module` VARCHAR(80) NOT NULL,
    `record_ref` VARCHAR(120) NULL,
    `description` TEXT NULL,
    `occurred_at` DATETIME NOT NULL,
    PRIMARY KEY (`audit_id`),
    CONSTRAINT `fk_auditlog_actor_id` FOREIGN KEY (`actor_id`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Client
CREATE TABLE IF NOT EXISTS `Client` (
                                        `client_id` INT NOT NULL AUTO_INCREMENT,
                                        `user_id` INT NULL,
                                        `business_name` VARCHAR(150) NOT NULL,
    `contact_name` VARCHAR(120) NOT NULL,
    `email` VARCHAR(120) NOT NULL,
    `phone` VARCHAR(20) NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`client_id`),
    UNIQUE KEY `uq_client_user_id` (`user_id`),
    CONSTRAINT `fk_client_user_id` FOREIGN KEY (`user_id`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Department
CREATE TABLE IF NOT EXISTS `Department` (
                                            `department_id` INT NOT NULL AUTO_INCREMENT,
                                            `name` VARCHAR(100) NOT NULL,
    PRIMARY KEY (`department_id`),
    UNIQUE KEY `uq_department_name` (`name`)
    );

-- Employee
CREATE TABLE IF NOT EXISTS `Employee` (
                                          `employee_id` INT NOT NULL AUTO_INCREMENT,
                                          `user_id` INT NULL,
                                          `department_id` INT NOT NULL,
                                          `name` VARCHAR(120) NOT NULL,
    `designation` VARCHAR(100) NOT NULL,
    `basic_salary` DECIMAL(12,2) NOT NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`employee_id`),
    UNIQUE KEY `uq_employee_user_id` (`user_id`),
    CONSTRAINT `fk_employee_user_id` FOREIGN KEY (`user_id`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_employee_department_id` FOREIGN KEY (`department_id`) REFERENCES `Department` (`department_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- EmployeeBiometric
CREATE TABLE IF NOT EXISTS `EmployeeBiometric` (
                                                   `biometric_id` INT NOT NULL AUTO_INCREMENT,
                                                   `employee_id` INT NOT NULL,
                                                   `finger_code` VARCHAR(100) NOT NULL,
    `template_ref` VARCHAR(255) NOT NULL,
    `device_type` VARCHAR(80) NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`biometric_id`),
    UNIQUE KEY `uq_employeebiometric_finger_code` (`finger_code`),
    CONSTRAINT `fk_employeebiometric_employee_id` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Attendance
CREATE TABLE IF NOT EXISTS `Attendance` (
                                            `attendance_id` INT NOT NULL AUTO_INCREMENT,
                                            `employee_id` INT NOT NULL,
                                            `attendance_date` DATE NOT NULL,
                                            `check_in` DATETIME NULL,
                                            `check_out` DATETIME NULL,
                                            `source` VARCHAR(30) NOT NULL,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`attendance_id`),
    UNIQUE KEY `uq_attendance_employee_id_attendance_date` (`employee_id`, `attendance_date`),
    CONSTRAINT `fk_attendance_employee_id` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- LeaveRequest
CREATE TABLE IF NOT EXISTS `LeaveRequest` (
                                              `leave_id` INT NOT NULL AUTO_INCREMENT,
                                              `employee_id` INT NOT NULL,
                                              `reviewer_id` INT NULL,
                                              `type` VARCHAR(50) NOT NULL,
    `reason` TEXT NULL,
    `start_date` DATE NOT NULL,
    `end_date` DATE NOT NULL,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`leave_id`),
    CONSTRAINT `fk_leaverequest_employee_id` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_leaverequest_reviewer_id` FOREIGN KEY (`reviewer_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Payroll
CREATE TABLE IF NOT EXISTS `Payroll` (
                                         `payroll_id` INT NOT NULL AUTO_INCREMENT,
                                         `employee_id` INT NOT NULL,
                                         `period` CHAR(7) NOT NULL,
    `basic_salary` DECIMAL(12,2) NOT NULL,
    `allowances` DECIMAL(12,2) NOT NULL DEFAULT 0,
    `deductions` DECIMAL(12,2) NOT NULL DEFAULT 0,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`payroll_id`),
    UNIQUE KEY `uq_payroll_employee_id_period` (`employee_id`, `period`),
    CONSTRAINT `fk_payroll_employee_id` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- SalaryPayment
CREATE TABLE IF NOT EXISTS `SalaryPayment` (
                                               `salary_payment_id` INT NOT NULL AUTO_INCREMENT,
                                               `payroll_id` INT NOT NULL,
                                               `recorded_by` INT NOT NULL,
                                               `paid_at` DATETIME NOT NULL,
                                               `amount` DECIMAL(12,2) NOT NULL,
    `method` VARCHAR(30) NOT NULL,
    `reference` VARCHAR(100) NULL,
    PRIMARY KEY (`salary_payment_id`),
    CONSTRAINT `fk_salarypayment_payroll_id` FOREIGN KEY (`payroll_id`) REFERENCES `Payroll` (`payroll_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_salarypayment_recorded_by` FOREIGN KEY (`recorded_by`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Service
CREATE TABLE IF NOT EXISTS `Service` (
                                         `service_id` INT NOT NULL AUTO_INCREMENT,
                                         `name` VARCHAR(100) NOT NULL,
    `description` TEXT NULL,
    `base_price` DECIMAL(12,2) NOT NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`service_id`),
    UNIQUE KEY `uq_service_name` (`name`)
    );

-- Package
CREATE TABLE IF NOT EXISTS `Package` (
                                         `package_id` INT NOT NULL AUTO_INCREMENT,
                                         `name` VARCHAR(120) NOT NULL,
    `price` DECIMAL(12,2) NOT NULL,
    `billing_cycle` VARCHAR(30) NOT NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`package_id`)
    );

-- PackageService
CREATE TABLE IF NOT EXISTS `PackageService` (
                                                `package_id` INT NOT NULL,
                                                `service_id` INT NOT NULL,
                                                `deliverable` VARCHAR(255) NULL,
    `quantity` INT NOT NULL,
    PRIMARY KEY (`package_id`, `service_id`),
    CONSTRAINT `fk_packageservice_package_id` FOREIGN KEY (`package_id`) REFERENCES `Package` (`package_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_packageservice_service_id` FOREIGN KEY (`service_id`) REFERENCES `Service` (`service_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Subscription
CREATE TABLE IF NOT EXISTS `Subscription` (
                                              `subscription_id` INT NOT NULL AUTO_INCREMENT,
                                              `client_id` INT NOT NULL,
                                              `package_id` INT NOT NULL,
                                              `start_date` DATE NULL,
                                              `end_date` DATE NULL,
                                              `billing_cycle` VARCHAR(30) NOT NULL,
    `agreed_fee` DECIMAL(12,2) NOT NULL,
    `next_bill_date` DATE NOT NULL,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`subscription_id`),
    CONSTRAINT `fk_subscription_client_id` FOREIGN KEY (`client_id`) REFERENCES `Client` (`client_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_subscription_package_id` FOREIGN KEY (`package_id`) REFERENCES `Package` (`package_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- ServiceRequest
CREATE TABLE IF NOT EXISTS `ServiceRequest` (
                                                `request_id` INT NOT NULL AUTO_INCREMENT,
                                                `client_id` INT NOT NULL,
                                                `package_id` INT NULL,
                                                `requirements` TEXT NOT NULL,
                                                `created_at` DATETIME NOT NULL,
                                                `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`request_id`),
    CONSTRAINT `fk_servicerequest_client_id` FOREIGN KEY (`client_id`) REFERENCES `Client` (`client_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_servicerequest_package_id` FOREIGN KEY (`package_id`) REFERENCES `Package` (`package_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- RequestItem
CREATE TABLE IF NOT EXISTS `RequestItem` (
                                             `request_item_id` INT NOT NULL AUTO_INCREMENT,
                                             `request_id` INT NOT NULL,
                                             `service_id` INT NOT NULL,
                                             `quantity` INT NOT NULL,
                                             `detail` TEXT NULL,
                                             PRIMARY KEY (`request_item_id`),
    CONSTRAINT `fk_requestitem_request_id` FOREIGN KEY (`request_id`) REFERENCES `ServiceRequest` (`request_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_requestitem_service_id` FOREIGN KEY (`service_id`) REFERENCES `Service` (`service_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Quotation
CREATE TABLE IF NOT EXISTS `Quotation` (
                                           `quotation_id` INT NOT NULL AUTO_INCREMENT,
                                           `request_id` INT NOT NULL,
                                           `subscription_id` INT NULL,
                                           `supersedes_id` INT NULL,
                                           `revision_no` INT NOT NULL,
                                           `valid_until` DATE NOT NULL,
                                           `discount` DECIMAL(12,2) NOT NULL DEFAULT 0,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`quotation_id`),
    CONSTRAINT `fk_quotation_request_id` FOREIGN KEY (`request_id`) REFERENCES `ServiceRequest` (`request_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_quotation_subscription_id` FOREIGN KEY (`subscription_id`) REFERENCES `Subscription` (`subscription_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_quotation_supersedes_id` FOREIGN KEY (`supersedes_id`) REFERENCES `Quotation` (`quotation_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- QuotationItem
CREATE TABLE IF NOT EXISTS `QuotationItem` (
                                               `quotation_item_id` INT NOT NULL AUTO_INCREMENT,
                                               `quotation_id` INT NOT NULL,
                                               `service_id` INT NOT NULL,
                                               `description` VARCHAR(255) NOT NULL,
    `quantity` DECIMAL(10,2) NOT NULL,
    `unit_price` DECIMAL(12,2) NOT NULL,
    PRIMARY KEY (`quotation_item_id`),
    CONSTRAINT `fk_quotationitem_quotation_id` FOREIGN KEY (`quotation_id`) REFERENCES `Quotation` (`quotation_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_quotationitem_service_id` FOREIGN KEY (`service_id`) REFERENCES `Service` (`service_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- QuotationReview
CREATE TABLE IF NOT EXISTS `QuotationReview` (
                                                 `review_id` INT NOT NULL AUTO_INCREMENT,
                                                 `quotation_id` INT NOT NULL,
                                                 `reviewer_id` INT NOT NULL,
                                                 `stage` VARCHAR(30) NOT NULL,
    `decision` VARCHAR(30) NOT NULL,
    `comments` TEXT NULL,
    `reviewed_at` DATETIME NOT NULL,
    PRIMARY KEY (`review_id`),
    CONSTRAINT `fk_quotationreview_quotation_id` FOREIGN KEY (`quotation_id`) REFERENCES `Quotation` (`quotation_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_quotationreview_reviewer_id` FOREIGN KEY (`reviewer_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Campaign
CREATE TABLE IF NOT EXISTS `Campaign` (
                                          `campaign_id` INT NOT NULL AUTO_INCREMENT,
                                          `quotation_id` INT NOT NULL,
                                          `manager_id` INT NOT NULL,
                                          `name` VARCHAR(150) NOT NULL,
    `start_date` DATE NOT NULL,
    `end_date` DATE NULL,
    `agency_fee` DECIMAL(12,2) NOT NULL,
    `ad_budget` DECIMAL(12,2) NOT NULL,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`campaign_id`),
    UNIQUE KEY `uq_campaign_quotation_id` (`quotation_id`),
    CONSTRAINT `fk_campaign_quotation_id` FOREIGN KEY (`quotation_id`) REFERENCES `Quotation` (`quotation_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_campaign_manager_id` FOREIGN KEY (`manager_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- CampaignAssignment
CREATE TABLE IF NOT EXISTS `CampaignAssignment` (
                                                    `campaign_id` INT NOT NULL,
                                                    `employee_id` INT NOT NULL,
                                                    `responsibility` VARCHAR(255) NOT NULL,
    PRIMARY KEY (`campaign_id`, `employee_id`),
    CONSTRAINT `fk_campaignassignment_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_campaignassignment_employee_id` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Task
CREATE TABLE IF NOT EXISTS `Task` (
                                      `task_id` INT NOT NULL AUTO_INCREMENT,
                                      `campaign_id` INT NOT NULL,
                                      `assignee_id` INT NOT NULL,
                                      `title` VARCHAR(180) NOT NULL,
    `priority` VARCHAR(20) NOT NULL,
    `deadline` DATE NULL,
    `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`task_id`),
    CONSTRAINT `fk_task_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_task_assignee_id` FOREIGN KEY (`assignee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- SocialAccount
CREATE TABLE IF NOT EXISTS `SocialAccount` (
                                               `account_id` INT NOT NULL AUTO_INCREMENT,
                                               `client_id` INT NOT NULL,
                                               `platform` VARCHAR(40) NOT NULL,
    `handle` VARCHAR(120) NOT NULL,
    `profile_url` VARCHAR(255) NULL,
    `active` BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (`account_id`),
    CONSTRAINT `fk_socialaccount_client_id` FOREIGN KEY (`client_id`) REFERENCES `Client` (`client_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- CampaignSocialAccount
CREATE TABLE IF NOT EXISTS `CampaignSocialAccount` (
                                                       `campaign_id` INT NOT NULL,
                                                       `account_id` INT NOT NULL,
                                                       PRIMARY KEY (`campaign_id`, `account_id`),
    CONSTRAINT `fk_campaignsocialaccount_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_campaignsocialaccount_account_id` FOREIGN KEY (`account_id`) REFERENCES `SocialAccount` (`account_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- AdExpense
CREATE TABLE IF NOT EXISTS `AdExpense` (
                                           `expense_id` INT NOT NULL AUTO_INCREMENT,
                                           `campaign_id` INT NOT NULL,
                                           `account_id` INT NULL,
                                           `spent_on` DATE NOT NULL,
                                           `amount` DECIMAL(12,2) NOT NULL,
    `platform` VARCHAR(40) NULL,
    `reference` VARCHAR(120) NULL,
    PRIMARY KEY (`expense_id`),
    CONSTRAINT `fk_adexpense_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_adexpense_account_id` FOREIGN KEY (`account_id`) REFERENCES `SocialAccount` (`account_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- CampaignReport
CREATE TABLE IF NOT EXISTS `CampaignReport` (
                                                `report_id` INT NOT NULL AUTO_INCREMENT,
                                                `campaign_id` INT NOT NULL,
                                                `period_start` DATE NOT NULL,
                                                `period_end` DATE NOT NULL,
                                                `reach` BIGINT NOT NULL DEFAULT 0,
                                                `impressions` BIGINT NOT NULL DEFAULT 0,
                                                `clicks` BIGINT NOT NULL DEFAULT 0,
                                                `conversions` BIGINT NOT NULL DEFAULT 0,
                                                `attributed_revenue` DECIMAL(12,2) NULL,
    `cost_basis` DECIMAL(12,2) NULL,
    `source` VARCHAR(100) NULL,
    PRIMARY KEY (`report_id`),
    CONSTRAINT `fk_campaignreport_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Content
CREATE TABLE IF NOT EXISTS `Content` (
                                         `content_id` INT NOT NULL AUTO_INCREMENT,
                                         `campaign_id` INT NOT NULL,
                                         `assignee_id` INT NOT NULL,
                                         `account_id` INT NULL,
                                         `type` VARCHAR(50) NOT NULL,
    `brief` TEXT NOT NULL,
    `status` VARCHAR(30) NOT NULL,
    `published_at` DATETIME NULL,
    `public_url` VARCHAR(255) NULL,
    PRIMARY KEY (`content_id`),
    CONSTRAINT `fk_content_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_content_assignee_id` FOREIGN KEY (`assignee_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_content_account_id` FOREIGN KEY (`account_id`) REFERENCES `SocialAccount` (`account_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- ContentVersion
CREATE TABLE IF NOT EXISTS `ContentVersion` (
                                                `content_version_id` INT NOT NULL AUTO_INCREMENT,
                                                `content_id` INT NOT NULL,
                                                `version_no` INT NOT NULL,
                                                `body` LONGTEXT NULL,
                                                `file_uri` VARCHAR(500) NULL,
    `created_at` DATETIME NOT NULL,
    PRIMARY KEY (`content_version_id`),
    UNIQUE KEY `uq_contentversion_content_id_version_no` (`content_id`, `version_no`),
    CONSTRAINT `fk_contentversion_content_id` FOREIGN KEY (`content_id`) REFERENCES `Content` (`content_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- ContentReview
CREATE TABLE IF NOT EXISTS `ContentReview` (
                                               `review_id` INT NOT NULL AUTO_INCREMENT,
                                               `content_version_id` INT NOT NULL,
                                               `reviewer_id` INT NOT NULL,
                                               `stage` VARCHAR(30) NOT NULL,
    `decision` VARCHAR(30) NOT NULL,
    `comments` TEXT NULL,
    `reviewed_at` DATETIME NOT NULL,
    PRIMARY KEY (`review_id`),
    CONSTRAINT `fk_contentreview_content_version_id` FOREIGN KEY (`content_version_id`) REFERENCES `ContentVersion` (`content_version_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_contentreview_reviewer_id` FOREIGN KEY (`reviewer_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Design
CREATE TABLE IF NOT EXISTS `Design` (
                                        `design_id` INT NOT NULL AUTO_INCREMENT,
                                        `campaign_id` INT NOT NULL,
                                        `designer_id` INT NOT NULL,
                                        `requirements` TEXT NOT NULL,
                                        `status` VARCHAR(30) NOT NULL,
    PRIMARY KEY (`design_id`),
    CONSTRAINT `fk_design_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_design_designer_id` FOREIGN KEY (`designer_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- DesignRevision
CREATE TABLE IF NOT EXISTS `DesignRevision` (
                                                `revision_id` INT NOT NULL AUTO_INCREMENT,
                                                `design_id` INT NOT NULL,
                                                `revision_no` INT NOT NULL,
                                                `file_uri` VARCHAR(500) NOT NULL,
    `created_at` DATETIME NOT NULL,
    PRIMARY KEY (`revision_id`),
    UNIQUE KEY `uq_designrevision_design_id_revision_no` (`design_id`, `revision_no`),
    CONSTRAINT `fk_designrevision_design_id` FOREIGN KEY (`design_id`) REFERENCES `Design` (`design_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- DesignReview
CREATE TABLE IF NOT EXISTS `DesignReview` (
                                              `review_id` INT NOT NULL AUTO_INCREMENT,
                                              `revision_id` INT NOT NULL,
                                              `reviewer_id` INT NOT NULL,
                                              `stage` VARCHAR(30) NOT NULL,
    `decision` VARCHAR(30) NOT NULL,
    `comments` TEXT NULL,
    `reviewed_at` DATETIME NOT NULL,
    PRIMARY KEY (`review_id`),
    CONSTRAINT `fk_designreview_revision_id` FOREIGN KEY (`revision_id`) REFERENCES `DesignRevision` (`revision_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_designreview_reviewer_id` FOREIGN KEY (`reviewer_id`) REFERENCES `Employee` (`employee_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Invoice
CREATE TABLE IF NOT EXISTS `Invoice` (
                                         `invoice_id` INT NOT NULL AUTO_INCREMENT,
                                         `quotation_id` INT NOT NULL,
                                         `campaign_id` INT NULL,
                                         `subscription_id` INT NULL,
                                         `period_start` DATE NULL,
                                         `period_end` DATE NULL,
                                         `issued_on` DATE NOT NULL,
                                         `due_on` DATE NOT NULL,
                                         `discount` DECIMAL(12,2) NOT NULL DEFAULT 0,
    PRIMARY KEY (`invoice_id`),
    CONSTRAINT `fk_invoice_quotation_id` FOREIGN KEY (`quotation_id`) REFERENCES `Quotation` (`quotation_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_invoice_campaign_id` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_invoice_subscription_id` FOREIGN KEY (`subscription_id`) REFERENCES `Subscription` (`subscription_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- InvoiceItem
CREATE TABLE IF NOT EXISTS `InvoiceItem` (
                                             `invoice_item_id` INT NOT NULL AUTO_INCREMENT,
                                             `invoice_id` INT NOT NULL,
                                             `service_id` INT NOT NULL,
                                             `description` VARCHAR(255) NOT NULL,
    `quantity` DECIMAL(10,2) NOT NULL,
    `unit_price` DECIMAL(12,2) NOT NULL,
    PRIMARY KEY (`invoice_item_id`),
    CONSTRAINT `fk_invoiceitem_invoice_id` FOREIGN KEY (`invoice_id`) REFERENCES `Invoice` (`invoice_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_invoiceitem_service_id` FOREIGN KEY (`service_id`) REFERENCES `Service` (`service_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );

-- Payment
CREATE TABLE IF NOT EXISTS `Payment` (
                                         `payment_id` INT NOT NULL AUTO_INCREMENT,
                                         `invoice_id` INT NOT NULL,
                                         `recorded_by` INT NOT NULL,
                                         `amount` DECIMAL(12,2) NOT NULL,
    `paid_at` DATETIME NOT NULL,
    `type` VARCHAR(30) NOT NULL,
    `method` VARCHAR(30) NOT NULL,
    `reference` VARCHAR(100) NULL,
    PRIMARY KEY (`payment_id`),
    CONSTRAINT `fk_payment_invoice_id` FOREIGN KEY (`invoice_id`) REFERENCES `Invoice` (`invoice_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT `fk_payment_recorded_by` FOREIGN KEY (`recorded_by`) REFERENCES `User` (`user_id`)
    ON UPDATE CASCADE ON DELETE RESTRICT
    );


CREATE TABLE IF NOT EXISTS `Project` (
 `project_id` INT NOT NULL AUTO_INCREMENT,
 `campaign_id` INT NOT NULL,
 `manager_id` INT NOT NULL,
 `name` VARCHAR(150) NOT NULL,
 `description` TEXT NULL,
 `start_date` DATE NOT NULL,
 `deadline` DATE NOT NULL,
 `priority` VARCHAR(20) NOT NULL,
 `status` VARCHAR(30) NOT NULL,
 `progress` INT NOT NULL DEFAULT 0,
 PRIMARY KEY (`project_id`),
 CONSTRAINT `fk_project_campaign` FOREIGN KEY (`campaign_id`) REFERENCES `Campaign` (`campaign_id`),
 CONSTRAINT `fk_project_manager` FOREIGN KEY (`manager_id`) REFERENCES `Employee` (`employee_id`)
);
CREATE TABLE IF NOT EXISTS `ProjectMember` (
 `project_id` INT NOT NULL,
 `employee_id` INT NOT NULL,
 `responsibility` VARCHAR(255) NOT NULL,
 PRIMARY KEY (`project_id`, `employee_id`),
 CONSTRAINT `fk_member_project` FOREIGN KEY (`project_id`) REFERENCES `Project` (`project_id`),
 CONSTRAINT `fk_member_employee` FOREIGN KEY (`employee_id`) REFERENCES `Employee` (`employee_id`)
);
CREATE TABLE IF NOT EXISTS `ProjectTask` (
 `project_id` INT NOT NULL,
 `task_id` INT NOT NULL,
 PRIMARY KEY (`project_id`, `task_id`),
 UNIQUE KEY `uq_project_task` (`task_id`),
 CONSTRAINT `fk_projecttask_project` FOREIGN KEY (`project_id`) REFERENCES `Project` (`project_id`),
 CONSTRAINT `fk_projecttask_task` FOREIGN KEY (`task_id`) REFERENCES `Task` (`task_id`)
);
CREATE TABLE IF NOT EXISTS `SocialPost` (
 `post_id` INT NOT NULL AUTO_INCREMENT,
 `content_version_id` INT NOT NULL,
 `account_id` INT NOT NULL,
 `scheduled_at` DATETIME NOT NULL,
 `status` VARCHAR(30) NOT NULL,
 `published_at` DATETIME NULL,
 `public_url` VARCHAR(255) NULL,
 PRIMARY KEY (`post_id`),
 CONSTRAINT `fk_post_content` FOREIGN KEY (`content_version_id`) REFERENCES `ContentVersion` (`content_version_id`),
 CONSTRAINT `fk_post_account` FOREIGN KEY (`account_id`) REFERENCES `SocialAccount` (`account_id`)
);
CREATE TABLE IF NOT EXISTS `Approval` (
 `approval_id` INT NOT NULL AUTO_INCREMENT,
 `subject_type` VARCHAR(30) NOT NULL,
 `subject_id` INT NOT NULL,
 `version_no` INT NOT NULL,
 `stage` VARCHAR(30) NOT NULL,
 `decision` VARCHAR(30) NOT NULL,
 `comments` TEXT NULL,
 `actor_id` INT NOT NULL,
 `reviewed_at` DATETIME NOT NULL,
 PRIMARY KEY (`approval_id`),
 CONSTRAINT `fk_approval_actor` FOREIGN KEY (`actor_id`) REFERENCES `User` (`user_id`)
);

-- Mark the matching application schema as installed after all tables exist.
INSERT IGNORE INTO `NexoraMigration` (`version`, `applied_at`) VALUES (1, CURRENT_TIMESTAMP);
