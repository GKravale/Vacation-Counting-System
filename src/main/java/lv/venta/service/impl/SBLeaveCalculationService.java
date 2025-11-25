package lv.venta.service.impl;

import lv.venta.model.SBLeaveCalculation;
import lv.venta.model.ScienceBaseElection;
import lv.venta.repo.ISBLeaveCalculationRepo;
import lv.venta.service.ISBLeaveCalculationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SBLeaveCalculationService implements ISBLeaveCalculationService {

    @Autowired
    private ISBLeaveCalculationRepo sBLeaveCalculationRepo;

    @Override
    public void create(float totalLeaveDays, float remainingLeaveDays, ScienceBaseElection scienceBaseElection) throws Exception {
        if (totalLeaveDays < 0 || remainingLeaveDays < 0 || scienceBaseElection == null || remainingLeaveDays > totalLeaveDays) {
            throw new Exception("Ievades parametri ir nepareizi.");
        }
        if (!sBLeaveCalculationRepo.existsByScienceBaseElection(scienceBaseElection)) {
            SBLeaveCalculation newSBLCalculation = new SBLeaveCalculation(totalLeaveDays, remainingLeaveDays,
                    scienceBaseElection);
            sBLeaveCalculationRepo.save(newSBLCalculation);
        } else {
            throw new Exception("Atvaļinājuma aprēķins zinātnes bāzes ievēlētam darbiniekam " + scienceBaseElection + " " + "jau eksistē.");
        }
    }

    @Override
    public SBLeaveCalculation retrieveById(int idSBLeaveCalculation) throws Exception {
        if (idSBLeaveCalculation < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        return sBLeaveCalculationRepo.findById(idSBLeaveCalculation).orElseThrow(() -> new Exception("Atvaļinājuma " +
                "aprēķins ar ID: " + idSBLeaveCalculation + " neeksistē"));
    }

    @Override
    public List<SBLeaveCalculation> retrieveAll() throws Exception {
        if (sBLeaveCalculationRepo.count() == 0) {
            throw new Exception("Datubāzē nav neviena atvaļinājuma aprēķina.");
        }
        return sBLeaveCalculationRepo.findAll();
    }

    //UPDATE pagaidām nav ko updeitot, jo nevajadzētu, lai lietotājs manuāli varētu mainīt

    @Override
    public void deleteById(int idSBLeaveCalculation) throws Exception {

        if (idSBLeaveCalculation < 0) {
            throw new Exception("Id nevar būt negatīvs");
        }

        SBLeaveCalculation sBLeaveCalculation = retrieveById(idSBLeaveCalculation);

        //TODO

        //        ProjectEmployee projectEmployee = projectLeaveCalculation.getProjectEmployee();
        //
        //        if (projectEmployee != null && projectEmployeeRepo.existsById(projectEmployee.getIdProjectEmployee
        //        ())) {
        //            throw new Exception("Atvaļinājuma aprēķinu nevar dzēst, jo tas ir piesaistīts esošam zinātnes
        //            bāzes ievēlētam darbiniekam."
        //            );
        //        }

        sBLeaveCalculationRepo.delete(sBLeaveCalculation);
    }

}
