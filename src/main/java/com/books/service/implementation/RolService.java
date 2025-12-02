package com.books.service.implementation;

import com.books.model.Rol;
import com.books.repository.IGenericRepository;
import com.books.repository.IRolRepository;
import com.books.service.IRolService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RolService extends GenericService<Rol, Integer> implements IRolService {

    private final IRolRepository repo;

    @Override
    protected IGenericRepository<Rol, Integer> getRepo() {return repo;}

    @Override
    public Page<Rol> listPage(Pageable pageable) {return repo.findAll(pageable);}
}