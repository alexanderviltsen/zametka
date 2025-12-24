package zametka.zametka.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "zametkas")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Zametka{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Заголовок не может быть пустым")
    @Size(min = 1, max = 100, message = "Заголовок должен быть от 1 до 100 символов")
    @Column(name = "title", nullable = false, length = 100)
    private String title;

    @Size(max = 255, message = "Описание не должно превышать 1000 символов")
    @Column(name = "description", length = 255)
    private String description;

    @Column(name = "is_completed", nullable = false)
    private boolean completed = false;

    @Column(name = "is_deleted", nullable = false)
    private boolean deleted = false;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

}
