function fetchOpportunities() {
    // 1. Collect all filter values
    const location = document.getElementById("location").value.trim();
    const causeArea = document.getElementById("causeArea").value;
    const skills = document.getElementById("skills").value;
    const eventDate = document.getElementById("eventDate").value;
    const preference = document.getElementById("preference").value;

    // List the parameters in the SAME ORDER as your Java Controller's if/else if logic
    const paramOrder = [
        { name: "location", value: location },
        { name: "causeAreas", value: causeArea }, // Using 'causeAreas' to match your backend @RequestParam
        { name: "skills", value: skills },
        { name: "preference", value: preference },
        { name: "eventDate", value: eventDate }
        // Note: You had 'organization' in the backend, but it's not in this frontend form, so we skip it.
    ];

    let params = new URLSearchParams();
    let foundFilter = false;

    // 2. CRITICAL FIX: Find and apply ONLY the first non-empty filter
    for (const param of paramOrder) {
        if (param.value && param.value.trim() !== "") {
            params.append(param.name, param.value.trim());
            foundFilter = true;
            break; // STOP here, because your backend ignores the rest!
        }
    }
    
    // Fallback: If no filters are selected, send a request with no parameters to get all results
    // You removed the check, so we ensure the function continues even if filters are empty.
    
    const url = `http://localhost:8080/oppurtunity/getIdea?${params.toString()}`;
    console.log("Fetching URL based on FIRST filter:", url);

    const listDiv = document.getElementById("results");
    if (listDiv) listDiv.style.opacity = 0;

    fetch(url)
        .then((response) => {
            if (!response.ok) throw new Error(`HTTP error! Status: ${response.status}`);
            return response.json();
        })
        .then((data) => {
            setTimeout(() => {
                const listDiv = document.getElementById("results");
                listDiv.innerHTML = "";

                if (!data || data.length === 0) {
                    listDiv.innerHTML = "<p>No opportunities found for selected filters.</p>";
                } else {
                    data.forEach((item) => {
                        // CRITICAL FIX 2: Create the link to the details page
                        const detailLink = `volunteer.html?id=${item.id}`;
                        
                        const card = document.createElement("div");
                        card.className = "opportunity-card";
                        card.innerHTML = `
                            <div class="opportunity-logo">
                                <img src="${item.logo || "imgs/logo.jpg"}" alt="Logo" style="width:80px;height:80px;border-radius:6px;">
                            </div>
                            <div class="opportunity-content">
                                <div class="opportunity-header">
                                    <h2>${item.title || "Untitled Opportunity"}</h2>
                                    <span class="org">${item.organization || "N/A"}</span>
                                </div>
                                <div class="opportunity-meta">
                                    ${item.preference ? `<span class="preference-tag">${item.preference}</span>` : ""}
                                    <span class="location-tag">📍 ${item.location || "Anywhere"}</span>
                                </div>
                                <p class="description">${item.description ? item.description.substring(0, 100) + '...' : "No description provided."}</p>
                                <div class="tags">
                                    <span class="cause">${item.causeArea || ""}</span>
                                    <span class="skill">${item.skills || ""}</span>
                                </div>
                                <div class="date">📅 Event Date: ${item.eventDate || "Not Available"}</div>
                                
                                <a href="${detailLink}" class="volunteer-btn">Volunteer</a>
                            </div>
                        `;
                        listDiv.appendChild(card);
                    });
                }
                if (listDiv) listDiv.style.opacity = 1;
            }, 400);
        })
        .catch((error) => {
            const listDiv = document.getElementById("results");
            if (listDiv) {
                listDiv.innerHTML = "<p style='color:red;'>Failed to fetch opportunities. Please check the backend console.</p>";
                listDiv.style.opacity = 1;
            }
            console.error("Error fetching data:", error);
        });
}
// ✅ Handle POST form submission (post idea)
document.getElementById("postidea")?.addEventListener("submit", async function (e) {
  e.preventDefault();

  let orgName =
    sessionStorage.getItem("organisationName") ||
    localStorage.getItem("organisationName");

  if (!orgName) {
    const manualInput = document.getElementById("manualOrgInput");
    if (manualInput && manualInput.value.trim() !== "") {
      orgName = manualInput.value.trim();
      localStorage.setItem("organisationName", orgName);
      sessionStorage.setItem("organisationName", orgName);
    } else {
      alert("Please enter your organisation name!");
      return;
    }
  }

  const title = document.getElementById("title").value;
  const description = document.getElementById("description").value;
  const eventDateValue = document.getElementById("eventDate").value;
  const skillsValue = document.getElementById("skills").value;
  const causeAreaValue = document.getElementById("causeArea").value;
  const locationValue = document.getElementById("location").value;
  const preferenceValue = document.getElementById("preference").value;

  const oppurtunityData = {
    organization: orgName,
    title: title,
    description: description,
    eventDate: eventDateValue,
    skills: skillsValue,
    causeArea: causeAreaValue,
    location: locationValue,
    preference: preferenceValue, 
  };

  console.log("Sending data to backend:", oppurtunityData);

  try {
    const response = await fetch("http://localhost:8080/oppurtunity/postidea",{
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify(oppurtunityData),
    });

    if (response.ok) {
      const data = await response.json();
      alert("✅ Idea posted successfully!");
      console.log("Saved:", data);
      document.getElementById("postidea").reset();
      // save org for future posts
      localStorage.setItem("organisationName", orgName);
      sessionStorage.setItem("organisationName", orgName);
      // update UI (if manual input exists)
      const span = document.getElementById("orgNameSpan");
      if (span) span.textContent = orgName;
      const manual = document.getElementById("manualOrgInput");
      if (manual) manual.style.display = "none";
    } else {
      const errMsg = await response.text();
      alert("⚠️ Error posting idea: " + errMsg);
    }
  } catch (error) {
    console.error("Error:", error);
    alert("❌ Could not connect to backend. Please try again later.");
  }
});

window.onload = function () {
  let orgName =
    sessionStorage.getItem("organisationName") ||
    localStorage.getItem("organisationName");

  const orgSpan = document.getElementById("orgNameSpan");

  if (orgSpan) {
    if (orgName) {
      orgSpan.textContent = orgName;
    } else {
      // inject input for manual organisation entry
      orgSpan.innerHTML = `<input type="text" id="manualOrgInput" placeholder="Enter organisation name" required style="padding:8px;border-radius:6px;border:1px solid #d7eeea;">`;
    }
  }

  const listDiv = document.getElementById("results");
  if (listDiv) {
    listDiv.style.opacity = 0;
    setTimeout(() => {
      listDiv.style.opacity = 1;
    }, 400);
  }
};

// ✅ Organisation Registration handler (recruitVolunteer)
document
  .getElementById("orgRegisterForm")
  ?.addEventListener("submit", async function (e) {
    e.preventDefault();

    const orgData = {
      orgName: document.getElementById("orgName").value,
      orgLocation: document.getElementById("orgLocation").value,
      orgAddress: document.getElementById("orgAddress").value,
      orgType: document.getElementById("orgType").value,
    };

    try {
      const response = await fetch(
        "http://localhost:8080/organisation/register",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json",
          },
          body: JSON.stringify(orgData),
        }
      );

      if (response.ok) {
        const result = await response.json();
        
        const savedName = orgData.orgName || result.orgName || result.name || "";
        if (savedName) {
          localStorage.setItem("organisationName", savedName);
          sessionStorage.setItem("organisationName", savedName);
        }
        alert("✅ Organisation Registered Successfully! ID: " + (result.id || ""));
        document.getElementById("orgRegisterForm").reset();

        const popup = document.getElementById("successPopup");
        if (popup) popup.style.display = "flex";
      } else {
        const errorText = await response.text();
        alert("Error: " + errorText);
      }
    } catch (error) {
      alert("Request failed: " + error);
      console.error(error);
    }
  });

function initializeUserField() {
    
    const userField = document.getElementById("userLoginField");
    const loggedUser = localStorage.getItem("loggedInUser");

    if (!userField) return; 

    if (loggedUser) {
        userField.textContent = loggedUser;
        userField.style.cursor = "pointer";
        
        userField.addEventListener("click", () => {
            if (confirm("Logout from " + loggedUser + "?")) {
                localStorage.removeItem("loggedInUser");
                
                userField.textContent = "Login/Sign up"; 
                window.location.reload(); 
            }
        });

    } else {
        userField.textContent = "Login/Sign up";
        userField.style.cursor = "pointer";
        userField.addEventListener("click", () => {
            window.location.href = "login.html";
        });
    }
}

async function loginUser() {
    const username = document.getElementById("username").value.trim();
    const password = document.getElementById("password").value.trim();

    const response = await fetch("http://localhost:8080/volunteermatch/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, password })
    });

    const data = await response.json();

    if (response.ok && data.status === "success") {
        localStorage.setItem("loggedInUser", username);
        alert("Welcome, " + username + "!");
        
        window.location.href = "index.html"; 
    } else {
        alert(data.message || "Invalid credentials");
    }
}
window.addEventListener("DOMContentLoaded", initializeUserField);