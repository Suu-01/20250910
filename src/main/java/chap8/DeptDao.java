package chap8;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;

import javax.sql.DataSource;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

@Component
public class DeptDao {
	
	private JdbcTemplate jdbcTemplate;
	
	public DeptDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	public int count() {
		return jdbcTemplate.queryForObject("select count(*) from dept", Integer.class);
	}
	
	public List<Dept> selectAll() {
		return jdbcTemplate.query("select * from dept",
				(rs, rowNum) -> {
					Dept dept = new Dept(rs.getInt("deptno"), rs.getString("dname"),
							rs.getString("loc"));
					return dept;
				});
	}
	
	public Dept selectBydeptno(int deptno) {
		List<Dept> results = jdbcTemplate.query("select * from dept where deptno = ?",
				(ResultSet rs, int rowNum) -> {
					Dept dept = new Dept(rs.getInt("deptno"), rs.getString("dname"),
							rs.getString("loc"));
					return dept;
		},deptno);
		return results.isEmpty() ? null : results.get(0);
	}
	
//	public Member selectByEmail2(String email) {
//		return jdbcTemplate.queryForObject("select * from member where email = ?",
//				new BeanPropertyRowMapper<>(Member.class)
//				,email);
//	}
	
	public void insert(Dept dept) {
		jdbcTemplate.update(
				"insert into dept (deptno, dname, loc) values (?, ?, ?)",
				dept.getDeptno(), dept.getDname(), dept.getLoc()
				);
	}
	
	public void delete(int deptno) {
		jdbcTemplate.update(
				"delete from dept where deptno = ?", deptno
				);
	}
	
	public void update(Dept dept) {
		jdbcTemplate.update(
				"update dept set dname = ?, loc = ? where deptno =?",
				dept.getDname(), dept.getLoc(), dept.getDeptno()
				);
	}
	
//	public void insert2(Member member) {
//		KeyHolder keyHolder = new GeneratedKeyHolder();
//		jdbcTemplate.update((con) -> {
//			PreparedStatement pstmt = con.prepareStatement(
//					"insert into member(email, password, name, regdate) value(?, ?, ?, ?)",
//					new String[] {"id"});
//			pstmt.setString(1, member.getEmail());
//			pstmt.setString(2, member.getPassword());
//			pstmt.setString(3, member.getName());
//			pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
//			return pstmt;
//		}, keyHolder);
		
//		jdbcTemplate.update(new PreparedStatementCreator() {
//			@Override
//			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
//				PreparedStatement pstmt = con.prepareStatement(
//					"insert into member(email, password, name, regdate) value(?, ?, ?, ?)",
//					new String[] {"id"});
//				pstmt.setString(1, member.getEmail());
//				pstmt.setString(2, member.getPassword());
//				pstmt.setString(3, member.getName());
//				pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
//				return pstmt;
//			}
//			
//		}, keyHolder);
//		Number keyValue = keyHolder.getKey();
//		member.setId(keyValue.longValue());
//	}
}
