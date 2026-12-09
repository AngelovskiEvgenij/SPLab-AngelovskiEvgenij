package ro.uvt.planner.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import ro.uvt.planner.model.ElementType;

import java.util.List;

/** What the API returns for a node; null fields are not written to JSON. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ElementView(Long id, ElementType type, String title, String details, List<ElementView> children) {
}
