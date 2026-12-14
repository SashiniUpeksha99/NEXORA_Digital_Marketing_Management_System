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
