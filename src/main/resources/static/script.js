const problemsContainer = document.getElementById("problems-container");
const problemCount = document.getElementById("problem-count");

const problemsPage = document.getElementById("problems-page");
const problemPage = document.getElementById("problem-page");
const submissionsPage = document.getElementById("submissions-page");

let currentProblemId = null;

// Show selected page
function showPage(page) {
    problemsPage.hidden = true;
    problemPage.hidden = true;
    submissionsPage.hidden = true;

    page.hidden = false;
}

// Load all problems
async function loadProblems() {
    try {
        const response = await fetch("/api/problems");

        if (!response.ok) {
            throw new Error("Failed to load problems");
        }

        const problems = await response.json();

        problemCount.textContent = `${problems.length} problems`;
        problemsContainer.innerHTML = "";

        if (problems.length === 0) {
            problemsContainer.textContent = "No problems available.";
            return;
        }

        problems.forEach(problem => {
            const card = document.createElement("div");
            card.className = "problem-card";

            const info = document.createElement("div");
            info.className = "problem-info";

            const title = document.createElement("h3");
            title.textContent = problem.title;

            const description = document.createElement("p");
            description.textContent = problem.description;

            const difficulty = document.createElement("span");
            difficulty.className = "difficulty";
            difficulty.textContent = problem.difficulty;

            info.append(title, description, difficulty);

            const button = document.createElement("button");
            button.className = "solve-btn";
            button.textContent = "Solve";

            button.addEventListener("click", () => {
                openProblem(problem.id);
            });

            card.append(info, button);
            problemsContainer.appendChild(card);
        });

    } catch (error) {
        console.error(error);
        problemsContainer.textContent = "Failed to load problems.";
    }
}

// Open selected problem
async function openProblem(problemId) {
    try {
        const response = await fetch(`/api/problems/${problemId}`);

        if (!response.ok) {
            throw new Error("Failed to load problem details");
        }

        const problem = await response.json();
        currentProblemId = problem.id;

        document.getElementById("detail-title").textContent = problem.title;
        document.getElementById("detail-description").textContent = problem.description;
        document.getElementById("detail-difficulty").textContent = problem.difficulty;

        // Reset previous submission result & AI box
        const resultDiv = document.getElementById("submission-result");
        resultDiv.className = "";
        resultDiv.textContent = "";

        const aiBox = document.getElementById("ai-explanation-box");
        aiBox.hidden = true;
        document.getElementById("ai-explanation-content").textContent = "";

        showPage(problemPage);

    } catch (error) {
        console.error(error);
        alert("Unable to load problem details.");
    }
}

// Fetch Gemini AI Explanation
async function fetchAIExplanation(code, errorMessage) {
    const aiBox = document.getElementById("ai-explanation-box");
    const aiContent = document.getElementById("ai-explanation-content");

    aiBox.hidden = false;
    aiContent.textContent = "🤖 Gemini is analyzing your error...";

    try {
        const response = await fetch("/api/ai/explain-error", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                code: code,
                errorMessage: errorMessage
            })
        });

        if (!response.ok) {
            const errText = await response.text();
            throw new Error(errText || "Failed to get AI explanation");
        }

        const data = await response.json();
        aiContent.textContent = data.explanation || "No explanation returned.";

    } catch (error) {
        console.error(error);
        aiContent.textContent = "⚠️ Could not load Gemini AI explanation: " + error.message;
    }
}

// Submit code
async function submitCode() {
    const code = document.getElementById("code-editor").value.trim();
    const userId = document.getElementById("submit-user-id").value;
    const submitBtn = document.getElementById("submit-code");
    const resultDiv = document.getElementById("submission-result");
    const aiBox = document.getElementById("ai-explanation-box");

    if (!code) {
        alert("Please write some Java code before submitting.");
        return;
    }

    if (!userId || Number(userId) <= 0) {
        alert("Please enter a valid User ID.");
        return;
    }

    submitBtn.disabled = true;
    submitBtn.textContent = "Submitting...";
    resultDiv.className = "";
    resultDiv.textContent = "";
    aiBox.hidden = true;

    try {
        const response = await fetch(`/api/submissions/user/${userId}/problem/${currentProblemId}`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                code: code,
                language: "JAVA"
            })
        });

        if (!response.ok) {
            const errText = await response.text();
            throw new Error(errText || "Submission failed");
        }

        const result = await response.json();
        resultDiv.className = result.status === "ACCEPTED" ? "success" : "error";

        let html = `<strong>Status:</strong> ${result.status}`;
        if (result.errorMessage) {
            html += `<pre style="margin-top: 10px; white-space: pre-wrap;">${result.errorMessage}</pre>`;
        }
        resultDiv.innerHTML = html;

        // ✅ YEH LINE MISSING THI: Error hone par Gemini AI ko call karein
        if (result.status !== "ACCEPTED" && result.errorMessage) {
            await fetchAIExplanation(code, result.errorMessage);
        }

    } catch (error) {
        console.error(error);
        resultDiv.className = "error";
        resultDiv.textContent = "Error: " + error.message;
    } finally {
        submitBtn.disabled = false;
        submitBtn.textContent = "Submit Code";
    }
}

// Load user's submissions
async function loadSubmissions() {
    const userId = document.getElementById("user-id").value;
    const container = document.getElementById("submissions-container");

    if (!userId || Number(userId) <= 0) {
        alert("Please enter a valid User ID.");
        return;
    }

    container.textContent = "Loading submissions...";

    try {
        const response = await fetch(`/api/submissions/user/${userId}`);

        if (!response.ok) {
            throw new Error("Failed to load submissions");
        }

        const submissions = await response.json();
        container.innerHTML = "";

        if (submissions.length === 0) {
            container.textContent = "No submissions found.";
            return;
        }

        submissions.forEach(submission => {
            const card = document.createElement("div");
            card.className = "submission-card";

            const title = document.createElement("h3");
            title.textContent = submission.problem?.title || "Problem";

            const status = document.createElement("p");
            status.textContent = "Status: " + submission.status;

            const language = document.createElement("p");
            language.textContent = "Language: " + submission.language;

            const date = document.createElement("p");
            date.textContent = "Submitted: " + submission.submittedAt;

            card.append(title, status, language, date);
            container.appendChild(card);
        });

    } catch (error) {
        console.error(error);
        container.textContent = "Unable to load submissions.";
    }
}

// Event Listeners
document.getElementById("problems-nav").addEventListener("click", () => {
    showPage(problemsPage);
});

document.getElementById("submissions-nav").addEventListener("click", () => {
    showPage(submissionsPage);
});

document.getElementById("back-to-problems").addEventListener("click", () => {
    showPage(problemsPage);
});

document.getElementById("submit-code").addEventListener("click", submitCode);
document.getElementById("load-submissions").addEventListener("click", loadSubmissions);

// Initial page load
loadProblems();