package com.example.demo.repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.jdbc.core.PreparedStatementSetter;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Employee;

@Repository("empRepo")
public class EmployeeRepository {
	List<Employee> list;
	@Autowired
	JdbcTemplate jdbcTemplate;

	public boolean isAddNewEmployee(Employee employee) {
		int value = jdbcTemplate.update("insert into employee(name,email,contact) values(?,?,?)",
				new PreparedStatementSetter() {
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, employee.getName());
						ps.setString(2, employee.getEmail());
						ps.setString(3, employee.getContact());
					}
				});
		return value > 0;
	}

	public List<Employee> getAllEmoloyees() {
		list = jdbcTemplate.query("select * from Employee", new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				Employee emp = new Employee();
				emp.setId(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setEmail(rs.getString(3));
				emp.setContact(rs.getString(4));
				return emp;
			}

		});
		return list;
	}

	public Employee getEmployeeById(int id) {
		list = jdbcTemplate.query("select * from employee where eid=?", new Object[] { id }, new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				Employee emp = new Employee();
				emp.setId(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setEmail(rs.getString(3));
				emp.setContact(rs.getString(4));
				return emp;
			}

		});
		return list.size() > 0 ? list.get(0) : null;
	}

	public boolean isDeleteById(int id) {
		int value = jdbcTemplate.update("delete from employee where eid=" + id);
		return value > 0 ? true : false;

	}

	public boolean isUpdate(Employee employee) {
		int value = jdbcTemplate.update("update employee set name=?,email=?,contact=? where eid=?",
				new PreparedStatementSetter() {

					@Override
					public void setValues(PreparedStatement ps) throws SQLException {
						ps.setString(1, employee.getName());
						ps.setString(2, employee.getEmail());
						ps.setString(3, employee.getContact());
						ps.setInt(4, employee.getId());
					}
		});
		return value > 0 ? true : false ;
	}
	public List<Employee> getEmployeeByPattern(String pattern)
	{
		List<Employee> list = jdbcTemplate.query("select * from employee where name like '%"+pattern+"%'", new RowMapper<Employee>() {

			@Override
			public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
				Employee emp = new Employee();
				emp.setId(rs.getInt(1));
				emp.setName(rs.getString(2));
				emp.setEmail(rs.getString(3));
				emp.setContact(rs.getString(4));
				return emp;
			}
		});
		return list.size()>0?list:null;
	}
}


