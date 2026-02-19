insert into tb_categoria(descricao) values('Curso');
insert into tb_categoria(descricao) values('Oficina');

insert into tb_atividade(nome, descricao, preco, categoria_id) values('Curso de HTML', 'Aprenda HTML de forma prática', 80.0, 1);
insert into tb_atividade(nome, descricao, preco, categoria_id) values('Oficina de Github', 'Controle versões de seus projetos', 50.0, 2);

insert into tb_participante(nome, email) values('José Silva', 'jose@gmail.com');
insert into tb_participante(nome, email) values('Tiago Faria', 'tiago@gmail.com');
insert into tb_participante(nome, email) values('Maria do Rosário', 'maria@gmail.com');
insert into tb_participante(nome, email) values('Teresa Silva', 'teresa@gmail.com');

insert into tb_atividade_participante(id_atividade, id_participante) values(1, 1);
insert into tb_atividade_participante(id_atividade, id_participante) values(1, 2);
insert into tb_atividade_participante(id_atividade, id_participante) values(1, 3);
insert into tb_atividade_participante(id_atividade, id_participante) values(2, 1);
insert into tb_atividade_participante(id_atividade, id_participante) values(2, 3);
insert into tb_atividade_participante(id_atividade, id_participante) values(2, 4);

insert into tb_bloco(inicio, fim, atividade_id) values(timestamp with time zone '2017-09-25T08:00:00Z', timestamp with time zone '2017-09-25T11:00:00Z', 1);
insert into tb_bloco(inicio, fim, atividade_id) values(timestamp with time zone '2017-09-25T14:00:00Z', timestamp with time zone '2027-09-25T18:00:00Z', 2);
insert into tb_bloco(inicio, fim, atividade_id) values(timestamp with time zone '2017-09-26T08:00:00Z', timestamp with time zone '2017-09-26T11:00:00Z', 2);