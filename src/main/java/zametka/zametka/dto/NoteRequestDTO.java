package zametka.zametka.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class NoteRequestDTO {

    @NotBlank(message = "Заголовок не может быть пустым")
    @Size(min = 1, max = 100, message = "Заголовок должен содержать от 1 до 100 символов")

    private String title;

    @NotBlank(message = "Описание не может быть пустым")
    @Size(min = 1, max = 1000, message = "Описание должно содержать от 1 до 1000 символов")

    private String description;
    private boolean completed = false;
}
