package com.github.kurb14.servletauth.validator;

import com.github.kurb14.servletauth.dto.CreateUserDto;
import com.github.kurb14.servletauth.exception.InvalidInputException;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;


@Component
@RequiredArgsConstructor
public class CreateUserDtoValidator implements ObjectValidator<CreateUserDto> {

    private final Validator validator;

    @Override
    public void validate(CreateUserDto object) {
        Set<ConstraintViolation<CreateUserDto>> violations = validator.validate(object);

        if (!violations.isEmpty()) {
            Map<String, List<String>> errors = violations.stream()
                    .collect(Collectors.groupingBy(
                            violation -> violation.getPropertyPath().toString(),
                            Collectors.mapping(ConstraintViolation::getMessage, Collectors.toList())
                    ));
            throw new InvalidInputException(errors);
        }
    }
}
