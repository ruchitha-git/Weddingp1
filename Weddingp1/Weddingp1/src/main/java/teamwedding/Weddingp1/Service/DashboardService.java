package teamwedding.Weddingp1.Service;

import org.springframework.stereotype.Service;

import teamwedding.Weddingp1.DTO.DashboardSummaryResponse;

import teamwedding.Weddingp1.Repositotary.Bookingrepo;
import teamwedding.Weddingp1.Repositotary.VendorRepo;
import teamwedding.Weddingp1.Repositotary.ThemesRepo;
import teamwedding.Weddingp1.Repositotary.Users11Repo;
import teamwedding.Weddingp1.Repositotary.WeddingRepo;
import teamwedding.Weddingp1.Repositotary.GuestRepo;
import teamwedding.Weddingp1.Repositotary.FeedbackRepo;
import teamwedding.Weddingp1.Repositotary.BudgetRepositry;
import teamwedding.Weddingp1.Repositotary.FoodRepositry;
import teamwedding.Weddingp1.Repositotary.Expenserepo;


@Service
public class DashboardService {


    private final Users11Repo usersRepository;

    private final WeddingRepo weddingRepository;

    private final GuestRepo guestRepository;

    private final Bookingrepo bookingRepository;

    private final VendorRepo vendorRepository;

    private final FoodRepositry foodRepository;

    private final BudgetRepositry budgetRepository;

    private final Expenserepo expensesRepository;

    private final ThemesRepo themesRepository;

    private final FeedbackRepo feedbackRepository;


    public DashboardService(

            Users11Repo usersRepository,

            WeddingRepo weddingRepository,

            GuestRepo guestRepository,

            Bookingrepo bookingRepository,

            VendorRepo vendorRepository,

            FoodRepositry foodRepository,

            BudgetRepositry budgetRepository,

            Expenserepo expensesRepository,

            ThemesRepo themesRepository,

            FeedbackRepo feedbackRepository) {


        this.usersRepository = usersRepository;

        this.weddingRepository = weddingRepository;

        this.guestRepository = guestRepository;

        this.bookingRepository = bookingRepository;

        this.vendorRepository = vendorRepository;

        this.foodRepository = foodRepository;

        this.budgetRepository = budgetRepository;

        this.expensesRepository = expensesRepository;

        this.themesRepository = themesRepository;

        this.feedbackRepository = feedbackRepository;

    }


    public DashboardSummaryResponse getDashboardSummary() {


        return new DashboardSummaryResponse(

                usersRepository.count(),

                weddingRepository.count(),

                guestRepository.count(),

                bookingRepository.count(),

                vendorRepository.count(),

                foodRepository.count(),

                budgetRepository.count(),

                expensesRepository.count(),

                themesRepository.count(),

                feedbackRepository.count()

        );

    }

}