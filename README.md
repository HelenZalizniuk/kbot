# kbot
kbot + helm

## CI/CD Pipeline

```mermaid
flowchart LR
    A[Push to develop] --> B[GitHub Actions: Build & Push]
    B --> C[Docker Build linux/amd64]
    C --> D[Push to ghcr.io]
    D --> E[Update tag in kbot/values.yaml]
    E --> F[ArgoCD Sync]
    F --> G[Kubernetes Deployment]
```