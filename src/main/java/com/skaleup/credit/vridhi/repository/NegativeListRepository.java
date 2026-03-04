package com.skaleup.credit.vridhi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skaleup.credit.vridhi.bean.AddressInfo;
import com.skaleup.credit.vridhi.model.NegativeListModel;


@Repository
public interface NegativeListRepository extends JpaRepository<NegativeListModel, Long> {

	List<NegativeListModel> findByBorrowername(String borrowername);
	List<NegativeListModel> findByDirectorname(String directorname);
	List<NegativeListModel> findByAddress(String address);
}