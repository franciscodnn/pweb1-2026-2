CREATE TABLE IF NOT EXISTS projects (
  id IDENTITY PRIMARY KEY,
  title VARCHAR(50) NOT NULL,
  description VARCHAR(200),   
  techs VARCHAR(200),
  repo_url VARCHAR(200),
  years_experience INT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);