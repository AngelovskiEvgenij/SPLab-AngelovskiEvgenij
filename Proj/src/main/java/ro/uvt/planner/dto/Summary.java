package ro.uvt.planner.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Summary(String title, int plannedMinutes, int doneMinutes, int remainingMinutes,
                      int progressPercent, Long daysUntilExam, Integer minutesPerDay) {
}
