package np.edu.nast.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import np.edu.nast.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
	

}
