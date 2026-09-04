create table if not exists customers (
  id UUID primary key default gen_random_uuid(),
  name varchar(150) not null,
  email varchar(50) not null,
  company_name varchar(100) not null,
  create_date timestamp not null

);


