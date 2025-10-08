create table if not exists gemini_api_password_job(
gemini_api_tool_id Integer not null,
gemini_api_tool_name varchar(255) null,
gemini_api_tool_registry varchar(255) null,
gemini_api_tool_start_time varchar(255) null,
gemini_api_tool_approved_time varchar(255) null,
gemini_api_tool_owner varchar(255) null,
authorized_device char null,
time_out_in_seconds varchar(255) null,
creation_date varchar(255) null,
modified_date varchar(255) null,
entity_state varchar(255) null,
constraint gemini_api_password_job_pk primary key(gemini_api_tool_id));