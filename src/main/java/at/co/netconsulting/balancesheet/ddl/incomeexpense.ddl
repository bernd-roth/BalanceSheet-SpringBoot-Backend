-- public.incomeexpense definition

-- Drop table

-- DROP TABLE public.incomeexpense;

CREATE TABLE public.incomeexpense (
	id serial4 NOT NULL,
	orderdate date NULL,
	who varchar(255) NULL,
	"position" varchar(255) NULL,
	income numeric(16, 2) NULL,
	expense numeric(16, 2) NULL,
	"location" varchar NULL,
	"comment" varchar NULL,
	created_at timestamp DEFAULT CURRENT_TIMESTAMP NULL,
	CONSTRAINT incomeexpense_pkey PRIMARY KEY (id)
);