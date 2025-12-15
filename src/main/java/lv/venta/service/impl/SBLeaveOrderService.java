package lv.venta.service.impl;

import lv.venta.model.SBLeaveOrder;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveOrderRepo;
import lv.venta.repo.IScienceBaseElectionRepo;
import lv.venta.service.ISBLeaveOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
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

        if (orderDate == null || periodStartDate == null || periodEndDate == null || scienceBaseElection == null || orderNr == null || leaveDays < 3) {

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

        ScienceBaseElection scienceBaseElection = sBLeaveOrder.getScienceBaseElection();

        if (scienceBaseElection != null && scienceBaseElectionRepo.existsById(scienceBaseElection.getIdScienceBaseElection())) {
            throw new Exception("Atvaļinājuma rīkojumu nevar dzēst, jo tas ir piesaistīts esošam zinātnes bāzes darbiniekam" +
                    ".");
        }

        sBLeaveOrderRepo.delete(sBLeaveOrder);
    }
}
