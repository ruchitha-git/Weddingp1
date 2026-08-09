package teamwedding.Weddingp1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import teamwedding.Weddingp1.Entity.Guests;
import teamwedding.Weddingp1.Service.GuestService;

import java.util.List;

@RestController
@RequestMapping("/Guest")
@CrossOrigin(origins = "http://localhost:3000")
public class GuestController {

    @Autowired
    private GuestService guestService;


    // ============================================================
    // INSERT GUEST
    // ============================================================

    @PostMapping("/insert/{wid}")
    public Guests insertdata(
            @PathVariable Long wid,
            @RequestBody Guests guests
    ) {

        return guestService.insertdata(
                wid,
                guests
        );
    }


    // ============================================================
    // COUNT ALL GUESTS
    // ============================================================

    @GetMapping("/count")
    public long getGuestCount() {

        return guestService.getUserCount();
    }


    // ============================================================
    // FETCH ALL GUESTS
    // ============================================================

    @GetMapping("/fetch")
    public List<Guests> fetchdata() {

        return guestService.fetchdata();
    }


    // ============================================================
    // FETCH GUEST BY ID
    // ============================================================

    @GetMapping("/fetch/{gid}")
    public Guests fetchdatabyid(
            @PathVariable Long gid
    ) {

        return guestService.fetchdatabyid(
                gid
        );
    }


    // ============================================================
    // UPDATE GUEST
    // ============================================================

    @PutMapping("/update/{gid}")
    public Guests updatedata(
            @PathVariable Long gid,
            @RequestBody Guests guests
    ) {

        return guestService.updatedata(
                gid,
                guests
        );
    }


    // ============================================================
    // REGENERATE QR CODE
    // ============================================================

    @PutMapping("/regenerate-qr/{gid}")
    public Guests regenerateQRCode(
            @PathVariable Long gid
    ) {

        return guestService.regenerateQRCode(
                gid
        );
    }


    // ============================================================
    // MARK ATTENDANCE
    // ============================================================

    @PutMapping("/attendance/{gid}")
    public Guests markAttendance(
            @PathVariable Long gid
    ) {

        return guestService.markAttendance(
                gid
        );
    }


    // ============================================================
    // MARK NOT ATTENDED
    // ============================================================

    @PutMapping("/not-attendance/{gid}")
    public Guests markNotAttended(
            @PathVariable Long gid
    ) {

        return guestService.markNotAttended(
                gid
        );
    }


    // ============================================================
    // DELETE GUEST
    // ============================================================

    @DeleteMapping("/delete/{gid}")
    public String deletedata(
            @PathVariable Long gid
    ) {

        return guestService.deletedata(
                gid
        );
    }
}