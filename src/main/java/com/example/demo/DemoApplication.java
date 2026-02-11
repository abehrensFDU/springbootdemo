//built off the default provided by spring web
package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*; //obviously i should only put what is needed but this is an example

@SpringBootApplication //autoconfigures and scans for components
@RestController
public class DemoApplication {
	public static void main(String[] args) { //main for the webserver
		SpringApplication.run(DemoApplication.class, args);
	}
//All these mappings below should probably be in their own controller class

	//also, if you right click in intellij over on the left, like on a folder, and then
// hit new, and then go to spring boot component, it will automate some stuff.
	@GetMapping("/hello") //Request Param just gets small details from the http response, THINK OF USING GET FOR DEBUG OUTPUT AND STUFF
	public String secretHamburger(@RequestParam(value = "name", defaultValue = "World") String name) { //if i do /hello?name=joe it will give that
		return String.format("You are named %s!", name);
	}
//now,  what if i want to use post? I can do RequestBody!!!
		@PostMapping("/input") //can put anything here,                       side note, requestbody would allow us to transfer the entire game state and is proper for returning objects
		public MessageData submit (@RequestBody MessageData input){
          	return new MessageData(input.userInput() + " I hijacked your message");
//final note, if you want to return errors and status codes, you can use
// ResponseEntity and that would let you

			//there is also built in validation, you can do
			// @Valid before responsebody and stuff, and in the class can use @NotBlank or @Size(min = 6)
			// followed by the var declaration. Even has pattern matching, etc
//The medium link has more details in messagedata.java
	}
}