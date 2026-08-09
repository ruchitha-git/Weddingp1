package teamwedding.Weddingp1.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import teamwedding.Weddingp1.Entity.Guests;
import teamwedding.Weddingp1.Entity.Wedding;
import teamwedding.Weddingp1.Repositotary.GuestRepo;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;

import java.util.List;

@Service
public class GuestService {

    @Autowired
    private GuestRepo guestRepo;

    @Autowired
    private WeddingRepo weddingRepo;

    @Autowired
    private QRCodeService qrCodeService;


    // ============================================================
    // INSERT GUEST
    // ============================================================

    public Guests insertdata(
            Long wid,
            Guests guests
    ) {

        // Find wedding
        Wedding wedding =
                weddingRepo.findById(wid)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Wedding not found with ID: " + wid
                                )
                        );


        // Connect guest with wedding
        guests.setWedding(wedding);


        // Default attendance status
        if (
                guests.getAttend_status() == null ||
                        guests.getAttend_status().trim().isEmpty()
        ) {

            guests.setAttend_status(
                    "NOT ATTENDED"
            );
        }


        // Save first to generate gid
        Guests savedGuest =
                guestRepo.save(guests);


        // ========================================================
        // QR CODE CONTENT
        // ========================================================

        String qrText =

                "WEDDING GUEST PASS\n" +

                        "----------------------\n" +

                        "Guest ID: "
                        + savedGuest.getGid()
                        + "\n" +

                        "Guest Name: "
                        + savedGuest.getGuest_name()
                        + "\n" +

                        "Phone: "
                        + savedGuest.getPhone_num()
                        + "\n" +

                        "Seat Number: "
                        + savedGuest.getSeat_num()
                        + "\n" +

                        "Attendance: "
                        + savedGuest.getAttend_status()
                        + "\n" +

                        "Wedding ID: "
                        + wid
                        + "\n" +

                        "Bride: "
                        + wedding.getBride_name()
                        + "\n" +

                        "Groom: "
                        + wedding.getGroom_name();


        // ========================================================
        // GENERATE QR CODE
        // ========================================================

        String qrCode =
                qrCodeService.generateQRCode(
                        qrText
                );


        // Save QR code
        savedGuest.setQR_CODE(
                qrCode
        );


        // Save again
        return guestRepo.save(
                savedGuest
        );
    }


    // ============================================================
    // COUNT ALL GUESTS
    // ============================================================

    public long getUserCount() {

        return guestRepo.count();
    }


    // ============================================================
    // FETCH ALL GUESTS
    // ============================================================

    public List<Guests> fetchdata() {

        return guestRepo.findAll();
    }


    // ============================================================
    // FETCH GUEST BY ID
    // ============================================================

    public Guests fetchdatabyid(
            Long gid
    ) {

        return guestRepo.findById(
                gid
        ).orElseThrow(() ->

                new RuntimeException(
                        "Guest not found with ID: " + gid
                )
        );
    }


    // ============================================================
    // UPDATE GUEST
    // ============================================================

    public Guests updatedata(
            Long gid,
            Guests guests
    ) {

        Guests existingGuest =
                guestRepo.findById(gid)
                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Guest not found with ID: "
                                                + gid
                                )
                        );


        // Update guest name
        if (
                guests.getGuest_name() != null
        ) {

            existingGuest.setGuest_name(
                    guests.getGuest_name()
            );
        }


        // Update phone
        if (
                guests.getPhone_num() != null
        ) {

            existingGuest.setPhone_num(
                    guests.getPhone_num()
            );
        }


        // Update attendance
        if (
                guests.getAttend_status() != null
        ) {

            existingGuest.setAttend_status(
                    guests.getAttend_status()
            );
        }


        // Update seat
        if (
                guests.getSeat_num() != null
        ) {

            existingGuest.setSeat_num(
                    guests.getSeat_num()
            );
        }


        // QR code is NOT updated here
        // Wedding is NOT updated here


        return guestRepo.save(
                existingGuest
        );
    }


    // ============================================================
    // REGENERATE QR CODE
    // ============================================================

    public Guests regenerateQRCode(
            Long gid
    ) {

        // Find guest
        Guests guest =
                guestRepo.findById(gid)
                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Guest not found with ID: "
                                                + gid
                                )
                        );


        // Get wedding
        Wedding wedding =
                guest.getWedding();


        if (wedding == null) {

            throw new RuntimeException(
                    "Wedding not connected to this guest"
            );
        }


        // Get wedding ID
        Long weddingId =
                wedding.getWedding_id();


        // Create new QR content
        String qrText =

                "WEDDING GUEST PASS\n" +

                        "----------------------\n" +

                        "Guest ID: "
                        + guest.getGid()
                        + "\n" +

                        "Guest Name: "
                        + guest.getGuest_name()
                        + "\n" +

                        "Phone: "
                        + guest.getPhone_num()
                        + "\n" +

                        "Seat Number: "
                        + guest.getSeat_num()
                        + "\n" +

                        "Attendance: "
                        + guest.getAttend_status()
                        + "\n" +

                        "Wedding ID: "
                        + weddingId
                        + "\n" +

                        "Bride: "
                        + wedding.getBride_name()
                        + "\n" +

                        "Groom: "
                        + wedding.getGroom_name();


        // Generate new QR
        String newQRCode =
                qrCodeService.generateQRCode(
                        qrText
                );


        // Update QR
        guest.setQR_CODE(
                newQRCode
        );


        // Save
        return guestRepo.save(
                guest
        );
    }


    // ============================================================
    // MARK GUEST AS ATTENDED
    // ============================================================

    public Guests markAttendance(
            Long gid
    ) {

        Guests guest =
                guestRepo.findById(gid)
                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Guest not found with ID: "
                                                + gid
                                )
                        );


        guest.setAttend_status(
                "ATTENDED"
        );


        return guestRepo.save(
                guest
        );
    }


    // ============================================================
    // MARK GUEST AS NOT ATTENDED
    // ============================================================

    public Guests markNotAttended(
            Long gid
    ) {

        Guests guest =
                guestRepo.findById(gid)
                        .orElseThrow(() ->

                                new RuntimeException(
                                        "Guest not found with ID: "
                                                + gid
                                )
                        );


        guest.setAttend_status(
                "NOT ATTENDED"
        );


        return guestRepo.save(
                guest
        );
    }


    // ============================================================
    // DELETE GUEST
    // ============================================================

    public String deletedata(
            Long gid
    ) {

        if (
                !guestRepo.existsById(gid)
        ) {

            return "Guest not found";
        }


        guestRepo.deleteById(
                gid
        );


        return "Guest deleted successfully";
    }
}