#!/bin/bash

# Exit on any error
set -e

# Store the current branch name
current_branch=$(git branch --show-current)

# Create a new orphan branch (temporary)
git checkout --orphan temp_branch

# Add all files
git add -A

# Create the initial commit
git commit -m "Initial commit"

# Delete the old branch
git branch -D "$current_branch"

# Rename temp_branch to the original branch name
git branch -m "$current_branch"

echo "Successfully squashed all commits into a single initial commit"
echo "Current git log:"
git log --oneline
