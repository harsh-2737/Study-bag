# Study Bag --- Features

## 1. Project Overview

**Study Bag** is a web-based document management system for students,
researchers, and academic users. It provides a unified library for
storing and managing documents and research references.

Users organize their library themselves using folders. The system does
not automatically move items into categories or impose a predefined
organizational hierarchy. AI-generated tags and keywords describe
library items and improve search and filtering.

## 2. Core Concepts

-   **Library:** A user's unified space containing folders, documents,
    and research references.
-   **Folder:** A user-managed hierarchical container for documents,
    references, and subfolders.
-   **Document:** An uploaded file, such as a PDF or DOCX.
-   **Reference:** A bibliographic record that can exist independently
    of an attached file.
-   **Reference attachment:** A document associated with a reference,
    such as the PDF of a research paper.
-   **Tag:** A descriptive keyword associated with a document or
    reference. Tags support discovery; they do not determine where an
    item is stored.
-   **Document version:** A separately stored file revision.
-   **Reference version:** A snapshot of a reference's bibliographic
    metadata at a point in time.

## 3. Functional Features

### 3.1 User Authentication and Account Management

-   Register a user account.
-   Log in and log out.
-   Manage account details.
-   Securely store passwords and protect authenticated endpoints.
-   The system has a single user type; separate Student, Researcher,
    Faculty, or administrative roles are not required.

### 3.2 Unified Library and Folder Management

-   Create nested folders.
-   View folder contents, including documents, references, and
    subfolders.
-   Rename and move library items.
-   Rename, move, and delete folders.
-   Preserve folder hierarchy when moving or restoring items.
-   Users decide how their library is organized.

### 3.3 Document Management

-   Upload documents to a selected folder.
-   View, preview, and download documents.
-   Update document information and metadata.
-   Move deleted documents to the recycle bin.
-   Detect identical files using file checksums.
-   Optionally identify likely similar documents using more advanced
    similarity techniques.

### 3.4 Research Reference Management

-   Add references manually.
-   Retrieve bibliographic metadata using a DOI or another supported
    identifier.
-   View and update reference details.
-   Import and export references using BibTeX and RIS formats.
-   Delete references by moving them to the recycle bin.
-   Attach one or more existing or newly uploaded documents to a
    reference.
-   Detect duplicate references using DOI and normalized bibliographic
    fields such as title and authors.

### 3.5 Version Management

-   Upload new versions of documents without overwriting earlier files.
-   View and download document version history.
-   Restore an earlier document version by creating a new current
    version from it.
-   Track changes to reference metadata using reference-version
    snapshots.
-   Detect stale updates using the version from which an edit was based.
-   Record version number, uploader, timestamp, and relevant change
    information.

**Versioning distinction:** Document versions represent different file
revisions. Reference versions represent changes to bibliographic
metadata. An attached PDF is a document and has its own independent
document-version history.

### 3.6 Metadata and Tag Management

-   Extract available document metadata, such as title, author,
    publication date, and keywords.
-   View and manually update item metadata.
-   Generate descriptive tags and keywords from document content or
    reference metadata using AI.
-   Allow users to accept, edit, add, or remove tags.
-   Store tags as searchable metadata.
-   Do not automatically assign items to folders or predefined
    categories.

### 3.7 Search, Filter, and Sort

-   Search documents and references by name/title, author, DOI,
    metadata, tags, and indexed document content.
-   Filter results by item type, tags, author, publication year, upload
    date, and other available metadata.
-   Sort results by relevant fields such as name, date added, or
    publication year.
-   Provide semantic search using natural-language queries and
    document/reference embeddings.

### 3.8 Sharing and Permissions

-   Share individual documents and references with other users.
-   Share folders and their contents.
-   Assign and manage permissions, such as read and write access.
-   Revoke access.
-   View items shared with the current user.
-   Apply folder permission inheritance consistently.
-   Enforce access checks on both reference metadata and attached
    document files.

**Write access:** Study Bag is not a document editor. A user with write
permission can download a document, edit it using an external
application, and upload the result as a new version.

### 3.9 Citation and Bibliography Management

-   Generate formatted citations from reference metadata.
-   Generate bibliographies from selected references.
-   Support common citation styles such as APA, IEEE, and MLA through a
    citation-formatting library or CSL-compatible implementation.
-   Import and export reference data using BibTeX and RIS.

### 3.10 Research Notes and Document Annotations

-   Create, view, update, and delete notes associated with documents or
    references.
-   Add annotations to documents.
-   Associate annotations with a specific document version and page or
    position.
-   View and manage annotations for the relevant version.

### 3.11 AI-Based Document Summarization

-   Generate summaries from supported document content.
-   Display and store generated summaries where appropriate.
-   Handle unsupported files and AI processing failures gracefully.

### 3.12 Recycle Bin

-   View deleted documents, references, and folders.
-   Display original locations where available.
-   Restore deleted items to their original locations when possible.
-   Permanently delete selected items and their associated stored data
    according to the deletion policy.

### 3.13 Notifications and Activity History

-   Generate notifications for sharing, permission changes, and new
    document versions.
-   View notifications and mark them as read or unread.
-   Record relevant library activities, including uploads, downloads,
    updates, deletions, sharing, and version uploads.
-   Display activity history where appropriate.

## 4. AI Scope

AI is used to assist discovery and understanding, not to organize the
user's folders.

  -----------------------------------------------------------------------
  Capability              AI requirement          Notes
  ----------------------- ----------------------- -----------------------
  Descriptive tag         Yes, for the planned AI Generate suggested tags
  generation              implementation          from content and
                                                  metadata.

  Semantic search         Typically yes           Uses embeddings and
                                                  similarity ranking.

  Document summarization  Yes                     Uses a language model
                                                  or summarization model.

  Advanced metadata       Optional                Basic metadata can be
  extraction                                      extracted with parsers;
                                                  AI can help with
                                                  unstructured or scanned
                                                  content.

  Similar-document        Optional                Checksums detect
  detection                                       identical files;
                                                  similarity models can
                                                  detect related content.

  Duplicate-reference     Not necessarily         DOI and normalized
  detection                                       metadata matching can
                                                  handle common cases.
  -----------------------------------------------------------------------

## 5. Out of Scope / Design Constraints

-   No separate user roles.
-   No built-in document editor.
-   No automatic folder organization.
-   No mandatory or system-imposed category hierarchy.
-   No separate research library: documents and references live in the
    same library and folder structure.
-   No separate collection feature in the current scope.
-   AI-generated tags are descriptive metadata and do not move or
    relocate library items.
