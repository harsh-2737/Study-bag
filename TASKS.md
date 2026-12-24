# Study Bag --- Development Tasks

This file is the implementation checklist for Study Bag. Tasks are
ordered by dependency: establish the project foundation first, then
build the core library and document workflows, followed by references,
collaboration, search, and AI.

## Development Principles

-   Build a working end-to-end slice before adding advanced features.
-   Keep the main application as a modular Spring Boot backend.
-   Use React + TypeScript for the frontend, PostgreSQL for structured
    data, and Python + FastAPI for AI processing.
-   Keep uploaded files outside the application source code and
    database.
-   Use database migrations (for example, Flyway) to manage schema
    changes.
-   Do not overwrite historical document versions.
-   Keep AI processing asynchronous and non-blocking.
-   Do not implement roles, automatic folder categorization, or
    collections in the current scope.

## Phase 0 --- Project Setup and Design

### 0.1 Repository and development environment

-   [ ] Create the `StudyBag/` root directory and initialize Git.
-   [ ] Create `frontend/`, `backend/`, and `ai-service/` directories.
-   [ ] Add `docs/`, `database/`, `storage/`, and `infrastructure/`
    directories.
-   [ ] Add a root `.gitignore` that excludes secrets, build outputs,
    dependencies, and uploaded files.
-   [ ] Create `.env.example` files containing variable names but no
    real secrets.
-   [ ] Write the initial root `README.md` with setup instructions.

### 0.2 Requirements and design

-   [ ] Finalize the functional requirements and project scope.
-   [ ] Create a use-case diagram.
-   [ ] Create the system architecture/component diagram.
-   [ ] Design the database ER diagram.
-   [ ] Define the folder, document, reference, attachment, and version
    relationships.
-   [ ] Define API naming conventions and common error-response format.
-   [ ] Decide supported file types and maximum upload size.
-   [ ] Define the initial sharing permission rules.

### 0.3 Initialize applications

-   [ ] Create the React + TypeScript + Vite frontend.
-   [ ] Create the Spring Boot backend.
-   [ ] Add Spring Web, Spring Data JPA, PostgreSQL Driver, Validation,
    Spring Security, and Flyway as appropriate.
-   [ ] Create a Python virtual environment for the AI service.
-   [ ] Initialize FastAPI and add a health-check endpoint.
-   [ ] Verify that all three applications can start locally.

**Milestone:** The repository is initialized, the architecture is
documented, and all application skeletons run.

## Phase 1 --- Backend Foundation and Authentication

### 1.1 Backend foundation

-   [ ] Configure PostgreSQL connection.
-   [ ] Configure Flyway migrations.
-   [ ] Establish package-by-feature structure.
-   [ ] Create common exception handling.
-   [ ] Create common API response and validation conventions.
-   [ ] Configure CORS for local frontend development.
-   [ ] Add basic backend health-check endpoint.

### 1.2 User accounts

-   [ ] Create the User entity and database migration.
-   [ ] Create registration request and response DTOs.
-   [ ] Implement registration with duplicate email/username checks.
-   [ ] Hash passwords securely.
-   [ ] Implement login and authenticated session/token handling.
-   [ ] Implement logout according to the chosen authentication
    strategy.
-   [ ] Implement account-detail retrieval and update.
-   [ ] Protect private API endpoints.
-   [ ] Test registration, login, logout, invalid credentials, and
    duplicate accounts.

### 1.3 Frontend foundation

-   [ ] Set up routing and application layout.
-   [ ] Create registration and login pages.
-   [ ] Connect authentication pages to backend APIs.
-   [ ] Implement authenticated route protection.
-   [ ] Create reusable form, loading, error, and confirmation
    components.

**Milestone:** A user can register, log in, access protected pages, and
log out.

## Phase 2 --- Unified Library and Folder Management

### 2.1 Database and backend

-   [ ] Create the Folder entity and migration.
-   [ ] Support parent-child folder relationships.
-   [ ] Implement create-folder API.
-   [ ] Implement list-folder-contents API.
-   [ ] Implement rename-folder API.
-   [ ] Implement move-folder API.
-   [ ] Validate that moving a folder cannot create a circular
    hierarchy.
-   [ ] Implement folder deletion using the recycle-bin strategy.
-   [ ] Implement rename and move operations for library items.

### 2.2 Frontend

-   [ ] Create the library page.
-   [ ] Build a folder tree or folder navigation panel.
-   [ ] Display the contents of the selected folder.
-   [ ] Add create, rename, move, and delete folder actions.
-   [ ] Add breadcrumbs for folder navigation.
-   [ ] Add empty, loading, and error states.

**Milestone:** A user can create and navigate nested folders. The
library UI is ready to display documents and references.

## Phase 3 --- Document Management and File Storage

### 3.1 File storage foundation

-   [ ] Define a storage abstraction so local storage can later be
    replaced by object storage.
-   [ ] Configure local file storage outside the source-code
    directories.
-   [ ] Generate safe, unique storage names rather than trusting
    uploaded filenames.
-   [ ] Store file metadata and storage paths in PostgreSQL.
-   [ ] Validate file type, size, and upload errors.
-   [ ] Ensure users cannot access files belonging to other users
    without permission.

### 3.2 Document operations

-   [ ] Create Document and DocumentVersion entities/migrations.
-   [ ] Implement document upload into a selected folder.
-   [ ] Calculate and store a SHA-256 checksum.
-   [ ] Detect identical files using checksums.
-   [ ] Define how duplicate-upload confirmation works.
-   [ ] Implement document listing within a folder.
-   [ ] Implement document details and metadata retrieval.
-   [ ] Implement document preview for supported formats.
-   [ ] Implement secure document download.
-   [ ] Implement document metadata update.
-   [ ] Implement document deletion through the recycle bin.

### 3.3 Frontend

-   [ ] Build document upload UI with progress and error handling.
-   [ ] Display documents in folder contents.
-   [ ] Add document details view.
-   [ ] Add preview and download actions.
-   [ ] Add duplicate-file warning and user decision flow.
-   [ ] Add delete confirmation.

**Milestone:** A user can upload, browse, preview, download, and delete
documents.

## Phase 4 --- Document Version Management

-   [ ] Finalize DocumentVersion fields and relationships.
-   [ ] Implement upload-new-version API.
-   [ ] Keep each version as a separate stored file.
-   [ ] Track version number, uploader, timestamp, checksum, and
    optional change note.
-   [ ] Implement version-history API.
-   [ ] Implement download of a selected historical version.
-   [ ] Implement restore by creating a new version from a selected old
    version.
-   [ ] Require the client to provide the base version when uploading an
    update.
-   [ ] Detect stale updates and return a version-conflict response.
-   [ ] Build version history and upload-version UI.
-   [ ] Test concurrent/stale uploads and restoration.

**Milestone:** Document history is preserved and users can upload,
inspect, download, and restore versions safely.

## Phase 5 --- Research Reference Management

### 5.1 Reference records

-   [ ] Create Reference and ReferenceVersion entities/migrations.
-   [ ] Implement manual reference creation.
-   [ ] Implement reference listing within folders.
-   [ ] Implement reference details and update.
-   [ ] Save metadata changes as reference-version snapshots.
-   [ ] Implement reference deletion through the recycle bin.

### 5.2 External metadata and import/export

-   [ ] Choose a DOI metadata provider (for example, Crossref).
-   [ ] Implement DOI lookup from the backend.
-   [ ] Let users review retrieved metadata before saving.
-   [ ] Implement BibTeX import.
-   [ ] Implement RIS import.
-   [ ] Validate and report malformed import records.
-   [ ] Implement BibTeX export.
-   [ ] Implement RIS export.

### 5.3 Attachments and duplicates

-   [ ] Create the ReferenceAttachment relationship.
-   [ ] Allow an existing document to be attached to a reference.
-   [ ] Allow a new upload to be associated with a reference.
-   [ ] Allow authorized users to view and remove attachments.
-   [ ] Check duplicate references by DOI.
-   [ ] Add normalized title/author matching when DOI is absent.
-   [ ] Build reference creation, editing, import, and attachment UI.

**Milestone:** Users can manage references and attach documents while
keeping reference metadata and document files independently versioned.

## Phase 6 --- Tags, Metadata, Search, and Citations

### 6.1 Metadata and tags

-   [ ] Define common and type-specific metadata fields.
-   [ ] Implement metadata viewing and manual editing.
-   [ ] Create Tag and item-tag association tables.
-   [ ] Implement add, edit, assign, and remove tag operations.
-   [ ] Ensure tags describe items but do not change folder placement.
-   [ ] Display tags on document and reference details pages.

### 6.2 Conventional search

-   [ ] Implement search by document name and reference title.
-   [ ] Add search by author, DOI, and available metadata.
-   [ ] Add search by tags.
-   [ ] Add full-text indexing for supported document content.
-   [ ] Implement filters for item type, tags, author, publication year,
    and date added.
-   [ ] Implement sorting.
-   [ ] Build search results and filter UI.

### 6.3 Citations and bibliography

-   [ ] Choose a citation formatting library or CSL-compatible
    implementation.
-   [ ] Implement citation generation for one reference.
-   [ ] Implement bibliography generation for selected references.
-   [ ] Add common styles such as APA, IEEE, and MLA.
-   [ ] Add copy and export options.
-   [ ] Build citation and bibliography UI.

**Milestone:** Users can find items using conventional search and
generate citations from saved references.

## Phase 7 --- Sharing and Collaboration

-   [ ] Define permission semantics for read and write access.
-   [ ] Create sharing and permission database structures.
-   [ ] Implement sharing of documents.
-   [ ] Implement sharing of references.
-   [ ] Implement folder sharing.
-   [ ] Implement permission inheritance for folder contents.
-   [ ] Define and implement explicit-permission precedence.
-   [ ] Implement permission modification and revocation.
-   [ ] Implement the shared-with-me view.
-   [ ] Enforce permissions on metadata, previews, downloads,
    attachments, and version operations.
-   [ ] Implement the download-edit-upload-new-version workflow for
    users with write permission.
-   [ ] Test unauthorized access and permission changes.

**Milestone:** Users can securely share library items and folders with
other users.

## Phase 8 --- Notes, Annotations, Recycle Bin, and Notifications

### 8.1 Notes and annotations

-   [ ] Create notes associated with documents and references.
-   [ ] Implement note create, view, update, and delete.
-   [ ] Choose a document viewer that supports PDF annotations.
-   [ ] Store annotations against a specific document version and
    page/position.
-   [ ] Implement annotation retrieval, update, and deletion.
-   [ ] Test that annotations remain associated with the correct
    version.

### 8.2 Recycle bin

-   [ ] Define deletion and retention behavior for documents,
    references, and folders.
-   [ ] Preserve original folder location and required relationships.
-   [ ] Implement recycle-bin listing.
-   [ ] Implement restore.
-   [ ] Handle name conflicts when restoring to the original folder.
-   [ ] Implement permanent deletion and associated-file cleanup.

### 8.3 Notifications and activity

-   [ ] Create notification and activity records.
-   [ ] Generate notifications for sharing and permission changes.
-   [ ] Generate notifications for new document versions.
-   [ ] Implement notification listing and read/unread status.
-   [ ] Record important library actions with actor and timestamp.
-   [ ] Build notification and activity-history UI.

**Milestone:** Collaboration-related workflows, annotations, recovery,
and activity visibility work end to end.

## Phase 9 --- AI Service and Intelligent Discovery

### 9.1 AI service foundation

-   [ ] Define the API contract between Spring Boot and FastAPI.
-   [ ] Add AI-service configuration and health checks.
-   [ ] Decide how the AI service receives document text (text payload
    or controlled internal file access).
-   [ ] Add request validation, timeouts, and error handling.
-   [ ] Add a processing-status model for asynchronous jobs.
-   [ ] Ensure an AI failure does not undo a successful document upload.

### 9.2 Text extraction and tag generation

-   [ ] Implement text extraction for supported document formats.
-   [ ] Add OCR for scanned PDFs if required.
-   [ ] Generate descriptive tags from document text and metadata.
-   [ ] Generate descriptive tags from reference metadata.
-   [ ] Return suggested tags to the backend.
-   [ ] Save accepted/generated tags with the item.
-   [ ] Allow users to edit or remove generated tags.
-   [ ] Test poor-quality, empty, and unsupported documents.

### 9.3 Summarization

-   [ ] Select a summarization model or provider.
-   [ ] Implement summary generation for supported documents.
-   [ ] Handle long documents using an appropriate chunking strategy.
-   [ ] Store summary results and processing status.
-   [ ] Add a generate/view-summary UI.

### 9.4 Semantic search

-   [ ] Select an embedding model.
-   [ ] Add pgvector or another chosen vector-storage solution.
-   [ ] Generate and store embeddings for document text and reference
    metadata.
-   [ ] Generate embeddings for search queries.
-   [ ] Retrieve and rank semantically similar items.
-   [ ] Combine semantic results with access-control filtering.
-   [ ] Add semantic search UI and test relevance.

**Milestone:** AI-generated tags, summaries, and semantic search are
integrated without taking control of users' folder organization.

## Phase 10 --- Testing, Security, and Deployment

### Testing

-   [ ] Add unit tests for service-layer business logic.
-   [ ] Add repository and database integration tests.
-   [ ] Add API integration tests.
-   [ ] Add frontend component and workflow tests.
-   [ ] Test file upload limits and invalid file types.
-   [ ] Test duplicate detection.
-   [ ] Test document and reference version histories.
-   [ ] Test folder moves, deletion, and restoration.
-   [ ] Test sharing and permission enforcement.
-   [ ] Test AI timeouts, failures, retries, and invalid outputs.
-   [ ] Test backup and recovery procedures.

### Security and reliability

-   [ ] Validate and sanitize user-provided filenames and metadata.
-   [ ] Store secrets in environment variables or a secret manager.
-   [ ] Restrict file access through authorized backend endpoints.
-   [ ] Apply upload limits and appropriate content-type checks.
-   [ ] Configure database backups.
-   [ ] Add application logging and health checks.
-   [ ] Review access-control checks for every protected operation.

### Deployment

-   [ ] Create Dockerfiles for frontend, backend, and AI service.
-   [ ] Configure Docker Compose for local integration.
-   [ ] Configure production environment variables.
-   [ ] Configure persistent file storage.
-   [ ] Configure database migrations on deployment.
-   [ ] Deploy the application.
-   [ ] Document installation, configuration, backup, and upgrade steps.

**Milestone:** Study Bag is tested, deployable, and documented.

## Recommended Starting Order

For the first implementation cycle, work only on these tasks:

1.  [ ] Complete the ER diagram and agree on the initial database
    entities.
2.  [ ] Initialize the Git repository and the three application
    skeletons.
3.  [ ] Connect Spring Boot to PostgreSQL and configure Flyway.
4.  [ ] Implement registration and login.
5.  [ ] Implement folder creation and folder navigation.
6.  [ ] Implement local file storage and document upload.
7.  [ ] Implement document listing, preview, and download.
8.  [ ] Implement checksum-based duplicate detection.
9.  [ ] Implement document version upload and version history.

Do not begin with the AI service. First make the core library and
document lifecycle work reliably.
