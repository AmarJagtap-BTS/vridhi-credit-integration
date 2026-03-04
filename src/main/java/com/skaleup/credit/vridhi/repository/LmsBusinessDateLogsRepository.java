package com.skaleup.credit.vridhi.repository;

import java.sql.Timestamp;

import org.springframework.data.jpa.repository.JpaRepository;

import com.skaleup.credit.vridhi.model.LmsBusinessDateLogs;

public interface LmsBusinessDateLogsRepository extends JpaRepository<LmsBusinessDateLogs, Long> {

	LmsBusinessDateLogs findTop1ByLmsblockedflagAndEodstartdatetimeLessThanAndIsactiveOrderByEodstartdatetimeDesc(Boolean lmsblockedflag, Timestamp eodstartdatetime, Integer isactive);
}
