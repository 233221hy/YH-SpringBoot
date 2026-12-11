package cn.xfywz.guozespring.entity.vo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

/**
 * 全局统计数据 VO
 */
@Data
@NoArgsConstructor
public class GlobalStatsVO {
    private Long teachingClassCount;   // 教学班级数
    private Long questionCount;        // 试题数量
    private Long courseCount;          // 课程总数
    private Long teacherCount;         // 教师人数
    private Long studentCount;         // 学生人数
    private Long assessmentCount;      // 课程测评总数(考试+作业)
    private Long examPersonCount;      // 考试记录行数（注意：非去重人数）
    private Map<String, Long> schoolCourseSelectCountMap; // 各学校选课记录行数
    private List<CourseRankVO> courseNameRankList;
    private Boolean hasPartialError = false;
}
