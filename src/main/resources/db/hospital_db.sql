CREATE DATABASE IF NOT EXISTS hospital_db;

USE hospital_db;

CREATE TABLE IF NOT EXISTS doctors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    specialization VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS patients (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    diagnosis VARCHAR(255),
    doctor_id BIGINT,
    CONSTRAINT fk_patient_doctor
    FOREIGN KEY (doctor_id)
    REFERENCES doctors(id)
    ON DELETE SET NULL
);

INSERT INTO doctors (name, specialization) VALUES
('Bác sĩ Nguyễn Văn A', 'Nội khoa'),
('Bác sĩ Trần Thị B', 'Ngoại khoa');

INSERT INTO patients (full_name, diagnosis, doctor_id) VALUES
('Nguyễn Văn Khách', 'Viêm họng', 1),
('Lê Văn Nhân', 'Đau dạ dày', 1),
('Trần Văn Tâm', 'Chấn thương phần mềm', 2);