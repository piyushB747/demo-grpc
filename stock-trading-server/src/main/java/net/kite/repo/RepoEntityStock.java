package net.kite.repo;

import net.kite.entity.EntityStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepoEntityStock extends JpaRepository<EntityStock,Long> {

    EntityStock findByStockSymbol(String symbolName);
}
