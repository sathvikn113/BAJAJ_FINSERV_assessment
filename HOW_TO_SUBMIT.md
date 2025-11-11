# 📤 Submission Guide for Bajaj Finserv Health Java Qualifier

## What You Need to Submit

### 1. GitHub Repository (Public)
✅ **Repository Structure:**
```
your-repo/
├── pom.xml
├── src/
│   └── main/
│       ├── java/
│       │   └── com/bajajfinservhealth/
│       │       └── WebhookQualifierApplication.java
│       └── resources/
│           └── application.properties
├── target/
│   └── webhook-qualifier.jar
├── README.md
└── .gitignore
```

### 2. JAR File Access
✅ **Two options:**

#### Option A: Include in Repository
```bash
# Create target directory in git
echo "!target/webhook-qualifier.jar" >> .gitignore
git add target/webhook-qualifier.jar
```

#### Option B: GitHub Release
1. Go to your repository
2. Click "Releases" → "Create a new release"
3. Upload `webhook-qualifier.jar`
4. Get the direct download URL

---

## 🚀 Step-by-Step Submission Process

### Step 1: Prepare Your Repository

1. **Create a new GitHub repository:**
   - Go to https://github.com/new
   - Name: `bajaj-finserv-qualifier` (or any name)
   - Visibility: **Public** ✅
   - Initialize with README: No (we have our own)

2. **Initialize Git in your project:**
```bash
cd /app
git init
git add pom.xml src/ README_SUBMISSION.md SUBMISSION_README.md .gitignore
git add target/webhook-qualifier.jar
git commit -m "Initial commit: Bajaj Finserv Health Java Qualifier"
```

3. **Push to GitHub:**
```bash
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPO.git
git branch -M main
git push -u origin main
```

### Step 2: Get the JAR Download Link

**Method 1: Direct GitHub Link**
```
https://github.com/YOUR_USERNAME/YOUR_REPO/raw/main/target/webhook-qualifier.jar
```

**Method 2: Via Release**
1. Create release on GitHub
2. Upload JAR file
3. Copy asset URL

### Step 3: Submit the Form

Go to: **https://forms.office.com/r/0QQ7C7x1eC**

**Fill in:**
- ✅ **GitHub Repository URL:**  
  `https://github.com/YOUR_USERNAME/YOUR_REPO.git`
  
- ✅ **JAR File Download Link:**  
  `https://github.com/YOUR_USERNAME/YOUR_REPO/raw/main/target/webhook-qualifier.jar`
  
- ✅ **Name:** Sathvik N
- ✅ **Registration Number:** U25UV22T040059
- ✅ **Email:** sathvik.n@campusuvce.in

---

## 📋 Pre-Submission Checklist

Before submitting, verify:

### ✅ Repository Checklist
- [ ] Repository is **PUBLIC**
- [ ] All source files are committed
- [ ] `pom.xml` is included
- [ ] JAR file is accessible
- [ ] README documentation is clear
- [ ] No sensitive data (API keys, passwords)

### ✅ JAR File Checklist
- [ ] JAR file is ~21MB
- [ ] Download link works (test in incognito mode)
- [ ] File name is `webhook-qualifier.jar`
- [ ] JAR executes correctly: `java -jar webhook-qualifier.jar`

### ✅ Code Checklist
- [ ] Personal details are correct (name, regNo, email)
- [ ] SQL query is for Question 1 (odd registration number)
- [ ] Application uses RestTemplate
- [ ] No controllers/endpoints (CommandLineRunner only)
- [ ] JWT token in Authorization header
- [ ] Proper error handling

### ✅ Documentation Checklist
- [ ] README explains the project
- [ ] Build instructions are clear
- [ ] SQL solution is documented
- [ ] API flow is explained

---

## 🧪 Final Testing Before Submission

### Test 1: Build from Scratch
```bash
cd /app
rm -rf target/
mvn clean package
```
**Expected:** BUILD SUCCESS + JAR created

### Test 2: Run the JAR
```bash
java -jar target/webhook-qualifier.jar
```
**Expected:**
- Webhook generation: 200 OK ✅
- Solution submission: 200 OK ✅
- Message: "Webhook processed successfully" ✅

### Test 3: Clone and Test (Simulate Reviewer)
```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPO.git test-repo
cd test-repo
mvn clean package
java -jar target/webhook-qualifier.jar
```

---

## 📞 Common Issues & Solutions

### Issue 1: JAR File Too Large for GitHub
**Solution:** Use Git LFS or GitHub Release
```bash
git lfs install
git lfs track "*.jar"
git add .gitattributes
```

### Issue 2: Repository Not Public
**Solution:** Go to Settings → Danger Zone → Change visibility

### Issue 3: JAR Download Link Not Working
**Solution:** Use raw GitHub URL:
```
https://github.com/USERNAME/REPO/raw/main/target/webhook-qualifier.jar
```

### Issue 4: Build Fails
**Solution:** Ensure Maven and Java 17 are installed:
```bash
mvn --version
java --version
```

---

## 🎯 What Evaluators Will Check

1. ✅ **Repository Access:** Can they clone it?
2. ✅ **Build Success:** Does `mvn clean package` work?
3. ✅ **JAR Execution:** Does the JAR run without errors?
4. ✅ **Webhook Flow:** Does it generate webhook and submit solution?
5. ✅ **Response:** Does it receive "success: true" message?
6. ✅ **Code Quality:** Is code clean and well-structured?
7. ✅ **Documentation:** Is README comprehensive?
8. ✅ **SQL Solution:** Is the SQL query correct for Question 1?

---

## 📌 Important Reminders

- ⏰ **Submission Deadline:** Check your assignment email
- 🔓 **Repository MUST be PUBLIC**
- 📦 **JAR must be directly downloadable** (no login required)
- ✅ **Test everything before submitting**
- 📧 **Double-check your email in the form**

---

## 📝 Example Submission

**GitHub Repository:**
```
https://github.com/sathvik-n/bajaj-finserv-qualifier.git
```

**JAR Download Link:**
```
https://github.com/sathvik-n/bajaj-finserv-qualifier/raw/main/target/webhook-qualifier.jar
```

---

## ✨ Good Luck!

Your implementation is complete and working. Follow this guide to submit correctly.

**Questions?** Review the assignment document or contact Bajaj Finserv support.

---

**Candidate:** Sathvik N  
**Registration:** U25UV22T040059  
**Email:** sathvik.n@campusuvce.in