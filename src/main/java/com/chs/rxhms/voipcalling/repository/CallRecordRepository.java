package com.chs.rxhms.voipcalling.repository;

import com.chs.rxhms.voipcalling.entity.CallRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CallRecordRepository extends JpaRepository<CallRecord, Long> {
    Optional<CallRecord> findTopByCallerIdAndReceiverIdOrderByStartTimeDesc(String callerId, String receiverId);
    List<CallRecord> findByCallerId(String callerId);
    List<CallRecord> findByReceiverId(String receiverId);
}