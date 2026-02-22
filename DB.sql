create table users (
   id bigserial primary key,
   username varchar(30) not null unique,
   email varchar(255) not null unique,
   password_hash varchar(255) not null,
   role varchar(10) default 'USER' check (role in ('USER', 'ADMIN')),
   created_at timestamp default current_timestamp
);

create table categories (
    id bigserial primary key,
    name varchar(100) not null unique,
    description text
);

create table habits (
    id bigserial primary key,
    name varchar(40) not null,
    description text,
    target_value numeric(10,2) default 1,
    target_unit varchar(50) default 'раз',
    category_id bigint references categories(id)

);

create table user_habits (
     id bigserial primary key,
     user_id bigint not null references users(id) on delete cascade,
     habit_id bigint references habits(id) on delete set null,
     custom_name varchar(100),
     target_value numeric(10,2) not null,
     target_unit varchar(50) not null,
     start_date date not null,
     is_active boolean default true,
     created_at timestamp default current_timestamp
);

create table habit_logs (
    id bigserial primary key,
    user_habit_id bigint not null references user_habits(id) on delete cascade,
    log_date date not null,
    completed_value numeric(10,2) default 1,
    notes text,
    logged_at timestamp default current_timestamp
);

create table friends (
    id bigserial primary key,
    user_id bigint not null references users(id) on delete cascade,
    friend_id bigint not null references users(id) on delete cascade,
    status varchar(20) default 'PENDING',
);
