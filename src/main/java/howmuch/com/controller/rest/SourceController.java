package howmuch.com.controller.rest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.session.SessionAuthenticationException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import howmuch.com.dto.ApiResponse;
import howmuch.com.dto.SourceDTO;
import howmuch.com.dto.SourceRecipeDTO;
import howmuch.com.service.SourceService;
import howmuch.com.vo.SourceRecipeVO;
import howmuch.com.vo.SourceVO;
import howmuch.com.vo.UnitVO;
import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/api/source")
public class SourceController {
	@Autowired
	private SourceService sourceService;
	
	@GetMapping("/getallsource")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<List<SourceDTO>>> GetAllSource(@AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<List<SourceDTO>> response;
		List<SourceDTO> source = sourceService.getAllSource(userDetails.getUsername());
		response = new ApiResponse<>(HttpStatus.OK.value(), "Get Source Success", source, null);
		return ResponseEntity.ok(response);
    }
	
	@GetMapping("/getallsourcerecipeingredients")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<List<SourceRecipeDTO>>> GetAllSourceRecipe(@RequestParam("SourceKey") String sourceKey, @AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<List<SourceRecipeDTO>> response;
		List<SourceRecipeDTO> sourceRecipes = sourceService.allSourceRecipeByUserIdSourceKey(userDetails.getUsername(), sourceKey);
		response = new ApiResponse<>(HttpStatus.OK.value(), "Get Source Recipe Success", sourceRecipes, null);
		return ResponseEntity.ok(response);
    }
	@PostMapping("/modifysoruce")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<Void>> ModifyUnit(@RequestBody @Valid SourceVO sourceVO, @AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<Void> response;
		sourceService.modify(userDetails.getUsername(), sourceVO);
		response = new ApiResponse<>(HttpStatus.OK.value(), "Modify Source Success", null, null);
		return ResponseEntity.ok(response);
    }
	
	@PostMapping("/addsoruce")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<Void>> AddUnit(@RequestBody @Valid SourceVO sourceVO, @AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<Void> response;
		sourceService.save(userDetails.getUsername(), sourceVO);
		response = new ApiResponse<>(HttpStatus.OK.value(), "Add Source Success", null, null);
		return ResponseEntity.ok(response);
    }
	@PostMapping("/modifysorucerecipe")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<Void>> ModifyUnit(@RequestBody @Valid SourceRecipeVO sourceRecipeVO, @AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<Void> response;
		sourceService.modifySourceRecipe(userDetails.getUsername(), sourceRecipeVO);
		response = new ApiResponse<>(HttpStatus.OK.value(), "Modify Source Recipe Success", null, null);
		return ResponseEntity.ok(response);
    }
	
	@PostMapping("/addsorucerecipe")
	@PreAuthorize("hasRole('USER')")
    public ResponseEntity<ApiResponse<Void>> AddUnit(@RequestBody @Valid SourceRecipeVO sourceRecipeVO, @AuthenticationPrincipal UserDetails userDetails) {
		ApiResponse<Void> response;
		sourceService.saveSourceRecipe(userDetails.getUsername(), sourceRecipeVO);
		response = new ApiResponse<>(HttpStatus.OK.value(), "Add Source Recipe Success", null, null);
		return ResponseEntity.ok(response);    
    }	
}
