package org.elearning.website.dao;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.elearning.website.model.Chapter;
import org.elearning.website.model.ChapterWiseTopic;
import org.elearning.website.model.Course;
import org.elearning.website.model.CourseDetail;
import org.elearning.website.model.Topic;
import org.elearning.website.model.Video;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository("courseWebDao")
public class CourseDaoImpl implements CourseDao {

	@Autowired
	JdbcTemplate template;

	// table names
	private String COURSE = "course";
	private String CHAPTER = "chapter";
	private String TOPIC = "topic";
	private String VIDEO = "video";
	private String INTERVIEW_QUESTION = "interviewquestion";
	private String ASSIGNMENT = "assignment";
	private String PRACTICE_TEST = "practicetest";

	@Override
	public List<Course> getAllCourses() {
		List<Course> courses = template.query("select * from " + COURSE + "", new RowMapper<Course>() {

			@Override
			public Course mapRow(ResultSet rs, int rowNum) throws SQLException {
				Course course = new Course();
				course.setCourseId(rs.getInt("courseId"));
				course.setCourseName(rs.getString("courseName"));
				course.setFees(rs.getInt("fees"));
				course.setNoOfHours(rs.getInt("noOfHours"));
				course.setBanner(rs.getString("banner"));
				course.setObjectives(rs.getString("objectives"));
				course.setPrerequisites(rs.getString("prerequisites"));

				return course;
			}
		});
		return courses;
	}

	@Override
	public CourseDetail getCourseDetailsById(int courseId) {
		Course course = getCourseByCourseId(courseId);

		List<Video> videos = new ArrayList<>();

		CourseDetail courseDetail = new CourseDetail();

		courseDetail.setCourse(course);

		courseDetail.setNoOfLectures(getNoOfLectureByCourseId(courseId));
		courseDetail.setNoOfInterviewQuestions(getNoOfInterviewQuestionsByCourseId(courseId));
		courseDetail.setNoOfAssignments(getNoOfAssignmentsByCourseId(courseId));
		courseDetail.setNoOfPracticeTests(getNoOfPracticeQuestionsByCourseId(courseId));

		List<Chapter> chapters = getAllChaptersOfCourse(courseId);
		List<ChapterWiseTopic> chapterWiseTopics = new ArrayList<>();
		for (Chapter chapter : chapters) {
			List<Topic> topics = new ArrayList<>();
			ChapterWiseTopic chapterWiseTopic = new ChapterWiseTopic();
			chapterWiseTopic.setChapter(chapter);
			template.query("select * from " + TOPIC + " where chapterId='" + chapter.getChapterId() + "'",
					new RowMapper<Topic>() {

						@Override
						public Topic mapRow(ResultSet resultSet, int arg1) throws SQLException {
							Topic topic = new Topic();
							topic.setTopicId(resultSet.getInt("topicId"));
							topic.setTopicName(resultSet.getString("topicName"));
							topic.setChapterId(resultSet.getInt("chapterId"));

							topics.add(topic);

							return topic;
						}
					});
			chapterWiseTopic.setTopics(topics);
			chapterWiseTopics.add(chapterWiseTopic);
		}
		courseDetail.setChapterWiseTopics(chapterWiseTopics);

		template.query(
				"select v.videoId, v.title, v.description, v.url, v.topicId from " + COURSE + " co join " + CHAPTER
						+ " ch on co.courseId=ch.courseId join " + TOPIC + " t on ch.chapterId=t.chapterId join "
						+ VIDEO + " v on t.topicId=v.topicId where co.courseId='" + courseId + "' limit 3",
				new RowMapper<Video>() {

					@Override
					public Video mapRow(ResultSet resultSet, int arg1) throws SQLException {
						Video video = new Video();
						video.setVideoId(resultSet.getInt("videoId"));
						video.setTitle(resultSet.getString("title"));
						video.setDescription(resultSet.getString("description"));
						video.setUrl(resultSet.getString("url"));
						video.setTopicId(resultSet.getInt("topicId"));

						videos.add(video);

						return video;
					}
				});
		courseDetail.setVideos(videos);
		return courseDetail;
	}

	private List<Chapter> getAllChaptersOfCourse(int courseId) {
		List<Chapter> chapters = template.query("select * from " + CHAPTER + " where courseId='" + courseId + "'",
				new RowMapper<Chapter>() {
					@Override
					public Chapter mapRow(ResultSet resultSet, int arg1) throws SQLException {
						Chapter chapter = new Chapter();
						chapter.setChapterId(resultSet.getInt("chapterId"));
						chapter.setChapterName(resultSet.getString("chapterName"));
						chapter.setCourseId(resultSet.getInt("courseId"));

						return chapter;
					}
				});
		return chapters;
	}

	private Course getCourseByCourseId(int courseId) {
		Course course;
		try {
			course = (Course) template.queryForObject("select * from " + COURSE + " where courseId=?",
					new Object[] { courseId }, new RowMapper<Course>() {

						@Override
						public Course mapRow(ResultSet resultSet, int rowNum) throws SQLException {
							Course course = new Course();
							course.setCourseId(resultSet.getInt("courseId"));
							course.setCourseName(resultSet.getString("courseName"));
							course.setFees(resultSet.getInt("fees"));
							course.setNoOfHours(resultSet.getInt("noOfHours"));
							course.setBanner(resultSet.getString("banner"));
							course.setObjectives(resultSet.getString("objectives"));
							course.setPrerequisites(resultSet.getString("prerequisites"));

							return course;
						}
					});
		} catch (Exception e) {
			course = new Course();
		}
		return course;
	}

	private int getNoOfLectureByCourseId(int courseId) {
		return template.queryForObject("select count(*) from " + VIDEO + " v join " + TOPIC
				+ " t on v.topicId=t.topicId join " + CHAPTER + " c on c.chapterId=t.chapterId join " + COURSE
				+ " cr on cr.courseId=c.courseId where cr.courseId='" + courseId + "'", Integer.class);
	}

	private int getNoOfInterviewQuestionsByCourseId(int courseId) {
		return template.queryForObject("select count(*) from " + INTERVIEW_QUESTION + " i join " + TOPIC
				+ " t on i.topicId=t.topicId join " + CHAPTER + " c on c.chapterId=t.chapterId join " + COURSE
				+ " cr on cr.courseId=c.courseId where cr.courseId='" + courseId + "'", Integer.class);
	}

	private int getNoOfAssignmentsByCourseId(int courseId) {
		return template.queryForObject("select count(*) from " + ASSIGNMENT + " a join " + TOPIC
				+ " t on a.topicId=t.topicId join " + CHAPTER + " c on c.chapterId=t.chapterId join " + COURSE
				+ " cr on cr.courseId=c.courseId where cr.courseId='" + courseId + "'", Integer.class);
	}

	private int getNoOfPracticeQuestionsByCourseId(int courseId) {
		return template.queryForObject("select count(*) from " + PRACTICE_TEST + " p join " + TOPIC
				+ " t on p.topicId=t.topicId join " + CHAPTER + " c on c.chapterId=t.chapterId join " + COURSE
				+ " cr on cr.courseId=c.courseId where cr.courseId='" + courseId + "'", Integer.class);
	}
}