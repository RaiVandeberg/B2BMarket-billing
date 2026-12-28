create table public.credit_card (
	id uuid not null,
	customer_id uuid,
	created_at timestamp with time zone,
	last_number varchar(255),
	brand varchar(255),
	exp_month integer,
	exp_year integer,
	gateway_code varchar(255),
	primary key (id)
);
