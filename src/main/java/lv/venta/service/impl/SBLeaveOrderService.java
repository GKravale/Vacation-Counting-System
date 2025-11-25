package lv.venta.service.impl;

import lv.venta.model.SBLeaveOrder;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveOrderRepo;
import lv.venta.service.ISBLeaveOrderService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class SBLeaveOrderService implements ISBLeaveOrderService {

    private ISBLeaveOrderRepo sBLeaveOrderRepo;

    @Override
    public void create(int orderNr, LocalDate orderDate, float leaveDays, LocalDate periodStartDate,
                       LocalDate periodEndDate, ScienceBaseElection scienceBaseElection) throws Exception {

        if (orderDate == null || periodStartDate == null || periodEndDate == null || scienceBaseElection == null || orderNr <= 0 || leaveDays < 3) {

            throw new Exception("Ievades parametri nav pareizi vai tie nevar būt tukši.");
        }

        if (orderDate.isBefore(LocalDate.now()) || periodStartDate.isBefore(LocalDate.now()) || periodEndDate.isBefore(LocalDate.now())) {

            throw new Exception("Datumi nevar būt pagātnē.");
        }

        if (!sBLeaveOrderRepo.existsByOrderNr(orderNr)) {
            SBLeaveOrder newSBLeaveOrder = new SBLeaveOrder(orderNr, orderDate, leaveDays, periodStartDate,
                    periodEndDate, scienceBaseElection);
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

        return sBLeaveOrderRepo.findById(idSBLeaveOrder).orElseThrow(() -> new Exception("Rīkojums ar ID: " + idSBLeaveOrder + " neeksistē"));
    }

    @Override
    public List<SBLeaveOrder> retrieveAll() throws Exception {
        if (sBLeaveOrderRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena rīkojuma.");
        }
        return sBLeaveOrderRepo.findAll();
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

        //TODO vai var izdzēst, ja ir piesaistīts zinatnes bazes ievelesanai? tas pats kas
        // ProjectLeaveCalculationService

        sBLeaveOrderRepo.delete(sBLeaveOrder);
    }
}
