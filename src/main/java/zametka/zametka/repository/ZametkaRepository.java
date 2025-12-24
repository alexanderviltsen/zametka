package zametka.zametka.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import zametka.zametka.entity.Zametka;

@Repository
public interface ZametkaRepository extends JpaRepository<Zametka, Long> {

}
