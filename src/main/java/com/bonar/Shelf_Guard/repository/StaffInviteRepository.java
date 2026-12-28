package com.bonar.Shelf_Guard.repository;

import com.bonar.Shelf_Guard.entities.StaffInvite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface StaffInviteRepository extends JpaRepository <StaffInvite, UUID> {
    Optional<StaffInvite> findByInviteId (UUID inviteId);


}
