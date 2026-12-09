package ro.uvt.planner.dto;

import ro.uvt.planner.model.ElementType;

import java.time.LocalDate;

/** JSON body of the "add" requests. Only the fields needed by the type are used. */
public record NewElementRequest(ElementType type, String title, LocalDate examDate, Integer credits,
                                String text, String url, Integer plannedMinutes, Integer progress) {
}
