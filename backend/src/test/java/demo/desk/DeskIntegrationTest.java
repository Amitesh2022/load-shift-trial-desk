package demo.desk;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import java.net.URI;
import java.net.http.*;
@SpringBootTest(webEnvironment=SpringBootTest.WebEnvironment.RANDOM_PORT,properties="spring.datasource.url=jdbc:h2:mem:desk;DB_CLOSE_DELAY=-1")
class DeskIntegrationTest {
 @LocalServerPort int port;
 HttpResponse<String> send(String method,String path,String body) throws Exception {
  var req=HttpRequest.newBuilder(URI.create("http://localhost:"+port+"/api"+path)).header("Content-Type","application/json")
   .method(method,body==null?HttpRequest.BodyPublishers.noBody():HttpRequest.BodyPublishers.ofString(body)).build();
  return HttpClient.newHttpClient().send(req,HttpResponse.BodyHandlers.ofString());
 }
 String input(String title,String stage,String ref,int amount,int target){return """
 {"title":"%s","owner":"Example review team","category":"Vehicle charging","stage":"%s","context":"%s","due":"2027-03-02","notes":"Example owner compared the two records and confirmed the result.","amount":%d,"target":%d}
 """.formatted(title,stage,ref,amount,target);}
 @Test void healthAndSeedSearch() throws Exception {
  assertEquals(200,send("GET","/health",null).statusCode());
  assertTrue(send("GET","/records?q=Depot",null).body().contains("Depot evening charge test"));
  assertEquals("[]",send("GET","/records?q=no-such-record",null).body());
 }
 @Test void createSearchAndRejectDuplicate() throws Exception {
  var json=input("Unique evidence record","Proposed","SHIFT-27",7,10);
  assertEquals(201,send("POST","/records",json).statusCode());
  assertEquals(409,send("POST","/records",json).statusCode());
  assertTrue(send("GET","/records?q=unique%20evidence",null).body().contains("Unique evidence record"));
 }
 @Test void gateAndUpdate() throws Exception {
  var blocked=input("Ineligible completion","Target met","SHIFT-28",7,10);
  var rejected=send("POST","/records",blocked);
  assertEquals(400,rejected.statusCode());
  assertTrue(rejected.body().contains("Observed reduction must reach the trial target before marking it met."));
  assertEquals(400,send("POST","/records","{}").statusCode());
  assertEquals(400,send("POST","/records",input("Bad reference","Proposed","NOPE",7,10)).statusCode());
  assertEquals(400,send("POST","/records",input("Bad quantity","Proposed","SHIFT-28",501,10)).statusCode());
  assertEquals(400,send("POST","/records",input("Zero target","Proposed","SHIFT-28",1,0)).statusCode());
  var valid=input("Revised evidence","Target met","SHIFT-18",11,10);
  assertEquals(404,send("PUT","/records/missing",valid).statusCode());
  assertEquals(200,send("PUT","/records/2",valid).statusCode());
  assertTrue(send("GET","/records?q=revised",null).body().contains("Revised evidence"));
 }
}
