package com.amazon.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.amazon.model.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

}
