import API_BASE_URL from "../config/api";

const API_URL = `${API_BASE_URL}/queries`;

export const fetchQueries = async () => {
  const response = await fetch(API_URL);
  if (!response.ok) throw new Error("Network response was not ok");
  return response.json();
};

export const submitQuery = async (queryData) => {
  const response = await fetch(API_URL, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify(queryData),
  });
  if (!response.ok) throw new Error("Submission failed");
  return response.json();
};

export const deleteQuery = async (id) => {
  const response = await fetch(`${API_URL}/${id}`, {
    method: "DELETE",
  });
  if (!response.ok) throw new Error("Deletion failed");
};
