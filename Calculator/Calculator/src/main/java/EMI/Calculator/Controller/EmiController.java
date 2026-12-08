package EMI.Calculator.Controller;


import EMI.Calculator.Service.EmiService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/emi")
@CrossOrigin(origins = "*") // Adjust for your frontend origin when deploying
public class EmiController {

    private final EmiService emiService;

    public EmiController(EmiService emiService) {
        this.emiService = emiService;
    }

    @GetMapping("/tenures")
    public List<Integer> getTenures() {
        return emiService.getAllowedTenures();
    }

    @PostMapping("/calculate")
    public ResponseEntity<?> calculateEmi(@RequestBody EmiRequest request) {
        try {
            if (request == null || request.principal() == null || request.tenureMonths() == null) {
                return ResponseEntity.badRequest()
                        .body(Map.of("error", "Principal and tenure are required."));
            }
            EmiService.EmiResponse response = emiService.calculate(
                    request.principal(),
                    request.tenureMonths()
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", ex.getMessage()));
        }
    }

    public record EmiRequest(Long principal, Integer tenureMonths) {}
}
