# Build Stats

<p align="center">
  <a href="https://github.com/jenkinsci/build-stats-plugin"><img alt="Jenkins hosting" src="https://img.shields.io/badge/Jenkins-jenkinsci%2Fbuild--stats--plugin-D24939?logo=jenkins&logoColor=white"></a>
  <a href="https://build-stats-plugin.xmuli.tech/"><img alt="Website" src="https://img.shields.io/badge/website-build--stats--plugin.xmuli.tech-3ca2ea"></a>
  <a href="https://github.com/XMuli/build-stats-plugin"><img alt="Original repository" src="https://img.shields.io/badge/GitHub-XMuli%2Fbuild--stats--plugin-173044"></a>
  <a href="https://www.jenkins.io/"><img alt="Jenkins 2.555.3 or newer" src="https://img.shields.io/badge/Jenkins-2.555.3%2B-D24939?logo=jenkins&logoColor=white"></a>
  <a href="https://adoptium.net/"><img alt="Java 21" src="https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white"></a>
  <a href="LICENSE"><img alt="MIT License" src="https://img.shields.io/badge/license-MIT-4d6270"></a>
</p>

<p align="center">
  <a href="https://github.com/jenkinsci/build-stats-plugin"><strong>GitHub</strong></a>
  &nbsp;&nbsp;·&nbsp;&nbsp;
  <a href="https://github.com/XMuli/build-stats-plugin"><strong>Original</strong></a>
  &nbsp;&nbsp;·&nbsp;&nbsp;
  <a href="https://build-stats-plugin.xmuli.tech/"><strong>Website</strong></a>
  &nbsp;&nbsp;·&nbsp;&nbsp;
  <a href="README.zh-CN.md"><strong>中文说明</strong></a>
</p>

Build Stats turns the builds you can see into one page: counts, duration, queue time, success rate, who triggered them, and pipeline stage time. It also shows this computer's CPU, memory, disk, GPU, and network.

Requires Jenkins 2.555.3 or newer, and Java 21 on the controller. After install, open `/build-stats`.

## Screenshots

### Overview

<p align="center">
  <a href="https://build-stats-plugin.xmuli.tech/#overview">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="docs/images/overview-dark.png">
      <img src="docs/images/overview.png" alt="Build Stats overview: heatmap, charts, and the status plate" width="860">
    </picture>
  </a>
</p>

Heatmap, cumulative machine time, success and failure, build count, time of day, success rate, result, machine time, trigger, and trigger account. Numbers come from builds visible to the signed-in user. [Open this section on the website](https://build-stats-plugin.xmuli.tech/#overview).

### One pipeline

<p align="center">
  <a href="https://build-stats-plugin.xmuli.tech/#pipeline">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="docs/images/pipeline-dark.png">
      <img src="docs/images/pipeline.png" alt="Duration, count, and success rate for one pipeline" width="860">
    </picture>
  </a>
</p>

Each pipeline has its own page. Stage duration is included when Pipeline: Stage View data exists. [Open this section on the website](https://build-stats-plugin.xmuli.tech/#pipeline).

### This computer

<p align="center">
  <a href="https://build-stats-plugin.xmuli.tech/#machine">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="docs/images/host-dark.png">
      <img src="docs/images/host.png" alt="This computer: CPU, memory, disk, GPU, and network" width="860">
    </picture>
  </a>
</p>

The machine running Jenkins: CPU, memory, disk, GPU, network, and disk throughput. The page is shown only when the controller runs on Windows. [Open this section on the website](https://build-stats-plugin.xmuli.tech/#machine).

### Status plates

The overview and each pipeline carry this plate. It follows the newest build in the current range.

<table>
  <tr>
    <td align="center" width="25%"><img src="docs/images/hybrid-zaiganle-en.jpg" alt="ON IT!" width="180"><br><strong>ON IT!</strong><br>Running</td>
    <td align="center" width="25%"><img src="docs/images/hybrid-ganwanle-en.jpg" alt="ALL DONE!" width="180"><br><strong>ALL DONE!</strong><br>Success</td>
    <td align="center" width="25%"><img src="docs/images/hybrid-ganbuwan-en.jpg" alt="NEVER-ENDING WORK" width="180"><br><strong>NEVER-ENDING WORK</strong><br>Failure or unstable</td>
    <td align="center" width="25%"><img src="docs/images/hybrid-buganle-en.jpg" alt="I QUIT!" width="180"><br><strong>I QUIT!</strong><br>Aborted or not built</td>
  </tr>
</table>

[See the plates on the website](https://build-stats-plugin.xmuli.tech/#plates).

## How to open it

After install, the chart icon at the top right of Jenkins opens the plugin. On the Jenkins home page, the status card sits at the bottom right. Drag it, dock it to the right edge, or close it. The picture opens Build Stats. The text under the picture opens that build.

<p align="center">
  <img src="docs/images/entry.svg" alt="Open Build Stats from the chart icon or the home status card" width="860">
</p>

<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="docs/images/home-dark.png">
    <img src="docs/images/home.png" alt="The status card on the Jenkins home page" width="280">
  </picture>
</p>

The page address is `/build-stats`. The page is in English unless you choose one of the other 13 [languages](#languages).

Time, language, the summary, and the status plate sit together at the top right.

- **Time** is 7 days, 30 days, 90 days, or All. The default is All.
- **Language** is the globe. English is used unless you choose another language. That choice stays in this browser.
- **Summary** is off until you turn it on. It shows the note about locally exported records, and the paragraph of runs, machine time, queue time, success rate, and trigger accounts.
- **Status plate** is on by default, on the Jenkins home page and on each pipeline page. **Home only** keeps the card on the Jenkins home page and hides it after you open a pipeline.

## Languages

The globe offers 14 languages. English is the default.

| Language | Code |
| --- | --- |
| English | `en` |
| 简体中文 (Simplified Chinese) | `zh_CN` |
| 繁體中文 (Traditional Chinese) | `zh_TW` |
| 日本語 (Japanese) | `ja` |
| 한국어 (Korean) | `ko` |
| Deutsch (German) | `de` |
| Français (French) | `fr` |
| Español (Spanish) | `es` |
| Português (Brazilian Portuguese) | `pt_BR` |
| Italiano (Italian) | `it` |
| Nederlands (Dutch) | `nl` |
| Polski (Polish) | `pl` |
| Русский (Russian) | `ru` |
| Türkçe (Turkish) | `tr` |

## About

The author and GitHub links are fixed. A replacement logo stays in this browser only. **Restore default** clears it.

| Field | Default |
| --- | --- |
| Author | XMuli |
| Website | https://build-stats-plugin.xmuli.tech/ |
| GitHub | https://github.com/jenkinsci/build-stats-plugin |
| Original | https://github.com/XMuli/build-stats-plugin |
| Logo | `src/main/webapp/images/logo.jpg` |

Replace `logo.jpg` to change the image every new browser sees.

## Build

JDK 21.

```
mvn package
```

The package is `target/build-stats.hpi`.

## Publish to the Jenkins update center

The plugin is hosted at [jenkinsci/build-stats-plugin](https://github.com/jenkinsci/build-stats-plugin). A release reaches [plugins.jenkins.io](https://plugins.jenkins.io) through `.github/workflows/cd.yaml` after ci.jenkins.io passes a pull request labeled `enhancement` or `bug`. Version numbers look like `123.vabcdef`, not `1.0.0`.

After that release is in the update center, install it from **Manage Jenkins → Plugins → Available plugins**. Search for `build-stats` or **Build Stats**.

A git tag can still attach an `.hpi` to a GitHub Release for a manual install. That release is not the Jenkins update center.
