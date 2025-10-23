// SOS Button Handler
document.getElementById('sos').addEventListener('click', () => {
  const btn = document.getElementById('sos');
  const originalText = btn.innerHTML;
  
  if (!navigator.geolocation) {
    showAlert('Geolocation not supported by this browser', 'danger');
    return;
  }
  
  // Show loading state
  btn.innerHTML = '<span class="loading"></span> Sending Alert...';
  btn.disabled = true;
  
  navigator.geolocation.getCurrentPosition(async pos => {
    const body = {
      reporter: 'Emergency User',
      latitude: pos.coords.latitude,
      longitude: pos.coords.longitude,
      description: 'EMERGENCY: SOS Alert triggered from web interface'
    };
    
    try {
      const res = await fetch('/api/incidents', {
        method: 'POST', 
        headers: {'Content-Type': 'application/json'}, 
        body: JSON.stringify(body)
      });
      
      if (res.ok) {
        showSuccessModal();
        loadIncidents();
      } else {
        showAlert('Failed to send SOS alert. Please try again.', 'danger');
      }
    } catch (error) {
      showAlert('Network error. Please check your connection.', 'danger');
    } finally {
      btn.innerHTML = originalText;
      btn.disabled = false;
    }
  }, err => {
    showAlert(`Location error: ${err.message}`, 'danger');
    btn.innerHTML = originalText;
    btn.disabled = false;
  });
});

// Load and display incidents
async function loadIncidents() {
  try {
    const res = await fetch('/api/incidents');
    const incidents = await res.json();
    
    updateStats(incidents);
    displayIncidents(incidents);
  } catch (error) {
    console.error('Failed to load incidents:', error);
  }
}

// Display incidents in modern card format
function displayIncidents(incidents) {
  const container = document.getElementById('incidents-container');
  const noIncidents = document.getElementById('no-incidents');
  
  if (incidents.length === 0) {
    noIncidents.style.display = 'block';
    return;
  }
  
  noIncidents.style.display = 'none';
  
  const incidentsHtml = incidents.map(incident => {
    const statusClass = incident.verified ? 'incident-verified' : 'incident-pending';
    const statusBadge = incident.verified ? 
      '<span class="badge bg-success badge-status"><i class="fas fa-check"></i> Verified</span>' :
      '<span class="badge bg-warning badge-status"><i class="fas fa-clock"></i> Pending</span>';
    
    const date = new Date(incident.reportedAt).toLocaleString();
    const confidence = Math.round(incident.confidence * 100);
    
    return `
      <div class="card incident-card ${statusClass} fade-in">
        <div class="card-body">
          <div class="d-flex justify-content-between align-items-start mb-2">
            <h6 class="card-title mb-0">
              <i class="fas fa-exclamation-triangle text-danger me-2"></i>
              Incident #${incident.id}
            </h6>
            ${statusBadge}
          </div>
          <p class="card-text">${incident.description}</p>
          <div class="incident-meta">
            <div class="row">
              <div class="col-md-6">
                <i class="fas fa-user me-1"></i> Reporter: ${incident.reporter || 'Anonymous'}
              </div>
              <div class="col-md-6">
                <i class="fas fa-clock me-1"></i> ${date}
              </div>
            </div>
            <div class="row mt-2">
              <div class="col-md-6">
                <i class="fas fa-map-marker-alt me-1"></i>
                <a href="https://maps.google.com/?q=${incident.latitude},${incident.longitude}" 
                   target="_blank" class="location-link">
                  ${incident.latitude.toFixed(4)}, ${incident.longitude.toFixed(4)}
                </a>
              </div>
              <div class="col-md-6">
                <i class="fas fa-chart-line me-1"></i> Confidence: ${confidence}%
              </div>
            </div>
          </div>
        </div>
      </div>
    `;
  }).join('');
  
  container.innerHTML = incidentsHtml;
}

// Update statistics
function updateStats(incidents) {
  const activeCount = incidents.filter(i => !i.verified).length;
  const verifiedCount = incidents.filter(i => i.verified).length;
  
  document.getElementById('activeCount').textContent = activeCount;
  document.getElementById('verifiedCount').textContent = verifiedCount;
}

// Show success modal
function showSuccessModal() {
  const modal = new bootstrap.Modal(document.getElementById('successModal'));
  modal.show();
}

// Show alert (for errors)
function showAlert(message, type) {
  // Create alert element
  const alert = document.createElement('div');
  alert.className = `alert alert-${type} alert-dismissible fade show position-fixed`;
  alert.style.cssText = 'top: 80px; right: 20px; z-index: 9999; min-width: 300px;';
  alert.innerHTML = `
    ${message}
    <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
  `;
  
  document.body.appendChild(alert);
  
  // Auto remove after 5 seconds
  setTimeout(() => {
    if (alert.parentNode) {
      alert.remove();
    }
  }, 5000);
}

// Initialize app
loadIncidents();

// Auto-refresh incidents every 30 seconds
setInterval(loadIncidents, 30000);
