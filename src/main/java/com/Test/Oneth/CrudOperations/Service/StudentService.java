package com.Test.Oneth.CrudOperations.Service;

import com.Test.Oneth.CrudOperations.Repository.StudentList;
import com.Test.Oneth.CrudOperations.Repository.StudentRepository;
import com.Test.Oneth.CrudOperations.src.StudentRequest;
import com.Test.Oneth.CrudOperations.src.StudentResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    @Autowired
//    never call new studentRepository()
    public StudentService(StudentRepository repository){
        this.studentRepository = repository;
    }

    public List<StudentResponse> getAllItems(){
        List<StudentResponse> responses  = new ArrayList<>();
        for(StudentList item: studentRepository.findAll()){
            responses.add(convertResponse(item));
        }
        return responses;
    }

    private StudentResponse convertResponse(StudentList item){
        return new StudentResponse(
                item.getSId(), item.getSName(),item.getSEmail(),item.getSPhoneNO(), item.getSAge(),item.isRegistered() );
    }


    public StudentResponse getItemById(int id){
        StudentList item = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        return convertResponse(item);
    }

    public StudentResponse addItem(StudentRequest request){
            StudentList item = new StudentList(0, request.getSName(),request.getSEmail(),request.getSPhoneNO(),request.getSAge(),request.isRegistered());
            StudentList save = studentRepository.save(item);
        return convertResponse(save);
    }

    public StudentResponse updateById(int id, StudentRequest request){
        StudentList item =  studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        item.setSName(request.getSName());
        item.setSEmail(request.getSEmail());
        item.setSPhoneNO(request.getSPhoneNO());
        item.setRegistered(request.isRegistered());

        item.setSAge(request.getSAge());
        return convertResponse(studentRepository.save(item));
    }

    public void deleteItemById(int id){
        if (!studentRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }
        studentRepository.deleteById(id);
    }

}
