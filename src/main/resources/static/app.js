const message = document.getElementById("message");

async function loadMonitors() {
  const response = await fetch("/monitors");
  if (!response.ok) {
    message.textContent = "Impossible de charger les sites.";
    return;
  }
  const monitors = await response.json();
  const tbody = document.getElementById("monitors");
  tbody.replaceChildren();

  for (const monitor of monitors) {
    const row = tbody.insertRow();
    row.insertCell().textContent = monitor.name;
    row.insertCell().textContent = monitor.url;

    const button = document.createElement("button");
    button.textContent = "Supprimer";
    button.addEventListener("click", () => deleteMonitor(monitor.id));
    row.insertCell().append(button);
  }
}

async function deleteMonitor(id) {
  const response = await fetch(`/monitors/${id}`, { method: "DELETE" });

  if (response.status === 204) {
    message.textContent = "Site supprimé.";
  } else if (response.status === 404) {
    message.textContent = "Ce site n'existe plus.";
  } else {
    message.textContent = "Erreur, réessaie.";
  }
  await loadMonitors();
}

document.getElementById("form").addEventListener("submit", async (event) => {
  event.preventDefault(); // empêche la page de se recharger

  const name = document.getElementById("name").value;
  const url = document.getElementById("url").value;

  const response = await fetch("/monitors", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ name, url })
  });

  if (response.status === 201) {
    message.textContent = "Site ajouté.";
    event.target.reset(); // vide le formulaire
    await loadMonitors();
  } else if (response.status === 400) {
    message.textContent = "Adresse non autorisée.";
  } else if (response.status === 409) {
    message.textContent = "Ce site est déjà dans la liste.";
  } else {
    message.textContent = "Erreur, réessaie.";
  }
});


loadMonitors();
