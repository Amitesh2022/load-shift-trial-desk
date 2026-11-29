package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Depot evening charge test","Depot lead","Vehicle charging","Proposed","SHIFT-17",LocalDate.now().plusDays(2),"Agree the reading window in the approved trial plan.",0,8));
  repo.insert("2",new DeskRecord.Input("Admin wing comfort trial","Building services","Comfort systems","Measuring","SHIFT-18",LocalDate.now().plusDays(6),"Review the baseline reading and check for an occupancy change.",6,8));
  repo.insert("3",new DeskRecord.Input("Work bay equipment pause","Workshop supervisor","Workshop equipment","Target met","SHIFT-19",LocalDate.now().plusDays(10),"Matched meter and baseline periods, and reached the target in the trial.",12,10));
  repo.insert("4",new DeskRecord.Input("Fleet break window","Fleet operations","Vehicle charging","Proposed","SHIFT-21",LocalDate.now().plusDays(14),"Confirm which planned charging session the meter series covers.",2,5));
  repo.insert("5",new DeskRecord.Input("Library hall setpoint review","Library facilities","Comfort systems","Measuring","SHIFT-22",LocalDate.now().plusDays(18),"Check comparable occupancy and record the measured result.",5,6));
  repo.insert("6",new DeskRecord.Input("Training workshop pause","Training centre team","Workshop equipment","Target met","SHIFT-23",LocalDate.now().plusDays(22),"The verified sample report showed a reduction above the target.",9,8));
  }};
 }
}
