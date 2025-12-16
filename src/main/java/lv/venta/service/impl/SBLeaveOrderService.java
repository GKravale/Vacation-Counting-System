package lv.venta.service.impl;

import lv.venta.model.SBLeaveOrder;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveOrderRepo;
import lv.venta.repo.IScienceBaseElectionRepo;
import lv.venta.service.ISBLeaveOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Service
public class SBLeaveOrderService implements ISBLeaveOrderService {

	@Autowired
	private ISBLeaveOrderRepo sBLeaveOrderRepo;

	@Autowired
	private IScienceBaseElectionRepo scienceBaseElectionRepo;

	@Override
	public void create(String orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate,
			LocalDate periodEndDate, ScienceBaseElection scienceBaseElection) throws Exception {

		if (orderDate == null || periodStartDate == null || periodEndDate == null || scienceBaseElection == null
				|| orderNr == null || leaveDays < 3) {

			throw new Exception("Ievades parametri nav pareizi vai tie nevar būt tukši.");
		}

		if (!sBLeaveOrderRepo.existsByOrderNr(orderNr)) {
			SBLeaveOrder newSBLeaveOrder = new SBLeaveOrder(orderNr, orderDate, leaveDays, periodStartDate,
					periodEndDate, scienceBaseElection, false);
			sBLeaveOrderRepo.save(newSBLeaveOrder);
		} else {
			throw new Exception("Rīkojums ar Nr: (" + orderNr + ") jau eksistē.");
		}

	}

	@Override
	public SBLeaveOrder retrieveById(int idSBLeaveOrder) throws Exception {

		if (idSBLeaveOrder < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}
		SBLeaveOrder sbLeaveOrder = sBLeaveOrderRepo.findById(idSBLeaveOrder).get();

		// ScienceBaseElection
		ScienceBaseElection sbe = sbLeaveOrder.getScienceBaseElection();
		if (sbe != null && sbe.isDeleted()) {
			ScienceBaseElection fakeSBE = new ScienceBaseElection();
			fakeSBE.setIdScienceBaseElection(0);
			sbLeaveOrder.setScienceBaseElection(fakeSBE);
		}
		
		return sbLeaveOrder;
		
	}

	@Override
	public List<SBLeaveOrder> retrieveAll() throws Exception {
		ArrayList<SBLeaveOrder> sbLeaveOrder = new ArrayList<>(sBLeaveOrderRepo.findByDeletedFalse());
		if (sbLeaveOrder.isEmpty()) {
			throw new Exception("Datubāzē nav neviena rīkojuma.");
		}

		ScienceBaseElection fakeSBE = new ScienceBaseElection();
		fakeSBE.setIdScienceBaseElection(0);

		for (SBLeaveOrder sbLO : sbLeaveOrder) {

			// ScienceBaseElection
			ScienceBaseElection sbe = sbLO.getScienceBaseElection();
			if (sbe != null && sbe.isDeleted()) {
				sbLO.setScienceBaseElection(fakeSBE);
			}
		}

		return sbLeaveOrder;
	}

	@Override
	public void updateById(int idSBLeaveOrder, LocalDate periodStartDate, LocalDate periodEndDate) throws Exception {

		SBLeaveOrder sBLeaveOrder = retrieveById(idSBLeaveOrder);

		sBLeaveOrder.setPeriodStartDate(periodStartDate);
		sBLeaveOrder.setPeriodEndDate(periodEndDate);

		sBLeaveOrderRepo.save(sBLeaveOrder);

	}

	@Override
	public void deleteById(int idSBLeaveOrder) throws Exception {

		if (idSBLeaveOrder < 0) {
			throw new Exception("Id nevar būt negatīvs");
		}

		SBLeaveOrder sBLeaveOrder = retrieveById(idSBLeaveOrder);

		sBLeaveOrder.setDeleted(true);

		sBLeaveOrderRepo.save(sBLeaveOrder);
	}
}
