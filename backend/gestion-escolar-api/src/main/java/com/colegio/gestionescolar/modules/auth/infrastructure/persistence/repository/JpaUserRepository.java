
package com.colegio.gestionescolar.modules.auth.infrastructure.persistence.repository;

import com.colegio.gestionescolar.modules.auth.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface JpaUserRepository extends JpaRepository<UserEntity, Long> {

    @Override
    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    Optional<UserEntity> findById(Long id);

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByUsernameOrEmail(String username, String email);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);

    List<UserEntity> findByStatusName(String name);

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    @Query("SELECT DISTINCT u FROM UserEntity u WHERE u.username = :username")
    Optional<UserEntity> findByUsername(@Param("username") String username);


    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    @Query("""
            SELECT DISTINCT u
            FROM UserEntity u
            JOIN u.roles r
            WHERE (
                :status IS NULL
                OR :status = ''
                OR u.status.name = :status
            )
            AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))
            )
            AND r.name = 'ADMIN'
            """)
    Page<UserEntity> searchByStatus(
            @Param("status") String status,
            @Param("search") String search,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    @Query("""
            SELECT DISTINCT u
            FROM UserEntity u
            JOIN u.roles r
            WHERE u.status.name = 'ACTIVE'
            AND r.name = 'ADMIN'
            AND (
                :search IS NULL
                OR :search = ''
                OR LOWER(u.username) LIKE LOWER(CONCAT('%', :search, '%'))
                OR LOWER(u.email) LIKE LOWER(CONCAT('%', :search, '%'))
            )
            ORDER BY u.username ASC
            """)
    List<UserEntity> searchActive(
            @Param("search") String search,
            Pageable pageable
    );

    @EntityGraph(attributePaths = {
            "status",
            "roles",
            "roles.permissions"
    })
    @Query(value = """
        SELECT *
        FROM users u
        WHERE u.status = 'ACTIVE'
        ORDER BY RAND()
        LIMIT :limit
        """, nativeQuery = true)
    List<UserEntity> findRandom(@Param("limit") Pageable limit);
}
