package entities;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Post {
	private Instant moment;
	private String title;
	private String content;
	private Integer likes;
	
	List<Comment> listComment;
	
	public Post() {
		this.listComment = new ArrayList<>();
	}

	public Post(Instant moment, String title, String content, Integer likes) {
		this.moment = moment;
		this.title = title;
		this.content = content;
		this.likes = likes;
		this.listComment = new ArrayList<>();
	}

	public Instant getMoment() {
		return moment;
	}

	public void setMoment(Instant moment) {
		this.moment = moment;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Integer getLikes() {
		return likes;
	}

	public void setLikes(Integer likes) {
		this.likes = likes;
	}
	
	public List<Comment> getListComment() {
		return listComment;
	}
	
	public void addComment(Comment Comment) {
		if(this.listComment.indexOf(Comment) != -1) {
			return;
		}
		
		listComment.add(Comment);
	}

	@Override
	public String toString() {
		DateTimeFormatter ftm = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss").withZone(ZoneId.systemDefault());
		StringBuilder sb = new StringBuilder();
		
		sb.append(this.title + "\n");
		sb.append(this.likes + " Likes - " + ftm.format(this.moment));
		sb.append("\n" + this.content);
		sb.append("\nComments:\n");
		for (Comment comment : listComment) {
			sb.append(comment + "\n");
		}
		
		return sb.toString();
	}
}
