package com.pm.patientservice.dto;

import com.pm.patientservice.dto.validators.CreatePatientValidationGroup;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record PatientRequestDTO (
        @NotBlank(message = "Tên là bắt buộc")
        @Size(max = 100, message = "Tên không được vượt quá 100 ký tự")
        String name,

        @NotBlank(message = "Email là bắt buộc")
        @Email(message = "Email không hợp lệ")
        String email,

        @NotBlank(message = "Địa chỉ là bắt buộc")
        String address,

        @NotBlank(message = "Ngày sinh là bắt buộc")
        String dateOfBirth,

        @NotBlank(
                groups = CreatePatientValidationGroup.class,
                message = "Ngày đăng ký là bắt buộc"
        )
        String registeredDate
) {
}
