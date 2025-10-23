package com.urbancrisis.backend.repo;

import com.urbancrisis.backend.model.Incident;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcIncidentRepository implements IncidentRepo {

    private final JdbcTemplate jdbc;
    private final SimpleJdbcInsert insert;

    public JdbcIncidentRepository(DataSource ds) {
        this.jdbc = new JdbcTemplate(ds);
    this.insert = new SimpleJdbcInsert(ds).withTableName("incident").usingGeneratedKeyColumns("id");
    }

    private final RowMapper<Incident> mapper = new RowMapper<>() {
        @Override
        public Incident mapRow(ResultSet rs, int rowNum) throws SQLException {
            Incident i = new Incident();
            i.setId(rs.getLong("id"));
            i.setReporter(rs.getString("reporter"));
            i.setLatitude(rs.getDouble("latitude"));
            i.setLongitude(rs.getDouble("longitude"));
            i.setDescription(rs.getString("description"));
            i.setReportedAt(rs.getTimestamp("reported_at").toInstant());
            i.setVerified(rs.getBoolean("verified"));
            i.setConfidence(rs.getDouble("confidence"));
            return i;
        }
    };

    @Override
    public Incident save(Incident incident) {
        if (incident.getId() == null) {
            Map<String, Object> params = new HashMap<>();
            params.put("reporter", incident.getReporter());
            params.put("latitude", incident.getLatitude());
            params.put("longitude", incident.getLongitude());
            params.put("description", incident.getDescription());
            params.put("reported_at", java.sql.Timestamp.from(incident.getReportedAt()));
            params.put("verified", incident.isVerified());
            params.put("confidence", incident.getConfidence());
            Number id = insert.executeAndReturnKey(params);
            incident.setId(id.longValue());
            return incident;
        } else {
            jdbc.update("UPDATE incident SET reporter=?,latitude=?,longitude=?,description=?,reported_at=?,verified=?,confidence=? WHERE id=?",
                    incident.getReporter(), incident.getLatitude(), incident.getLongitude(), incident.getDescription(), java.sql.Timestamp.from(incident.getReportedAt()), incident.isVerified(), incident.getConfidence(), incident.getId());
            return incident;
        }
    }

    @Override
    public List<Incident> findAll() {
        return jdbc.query("SELECT * FROM incident ORDER BY reported_at DESC", mapper);
    }

    @Override
    public Optional<Incident> findById(Long id) {
        List<Incident> list = jdbc.query("SELECT * FROM incident WHERE id = ?", mapper, id);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }
}
