/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.tke.v20180525.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ImageCache extends AbstractModel {

    /**
    * <p>镜像缓存Id</p>
    */
    @SerializedName("ImageCacheId")
    @Expose
    private String ImageCacheId;

    /**
    * <p>镜像缓存名称</p>
    */
    @SerializedName("ImageCacheName")
    @Expose
    private String ImageCacheName;

    /**
    * <p>镜像缓存大小。单位：GiB</p>
    */
    @SerializedName("ImageCacheSize")
    @Expose
    private Long ImageCacheSize;

    /**
    * <p>镜像缓存包含的镜像列表</p>
    */
    @SerializedName("Images")
    @Expose
    private String [] Images;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreationTime")
    @Expose
    private String CreationTime;

    /**
    * <p>到期时间</p>
    */
    @SerializedName("ExpireDateTime")
    @Expose
    private String ExpireDateTime;

    /**
    * <p>镜像缓存事件信息</p>
    */
    @SerializedName("Events")
    @Expose
    private ImageCacheEvent [] Events;

    /**
    * <p>最新一次匹配到镜像缓存的时间</p>
    */
    @SerializedName("LastMatchedTime")
    @Expose
    private String LastMatchedTime;

    /**
    * <p>镜像缓存对应的快照Id</p>
    */
    @SerializedName("SnapshotId")
    @Expose
    private String SnapshotId;

    /**
    * <p>镜像缓存状态，可能取值：<br>Pending：创建中<br>Ready：创建完成<br>Failed：创建失败<br>Updating：更新中<br>UpdateFailed：更新失败<br>只有状态为Ready时，才能正常使用镜像缓存</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
    */
    @SerializedName("RetentionDays")
    @Expose
    private Long RetentionDays;

    /**
    * <p>镜像拉取凭证</p>
    */
    @SerializedName("ImageRegistryCredentials")
    @Expose
    private ImageRegistryCredential [] ImageRegistryCredentials;

    /**
    * <p>腾讯云标签</p>
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * <p>镜像缓存类型</p>
    */
    @SerializedName("ImageCacheType")
    @Expose
    private String ImageCacheType;

    /**
    * <p>镜像缓存所属snapshotter类型</p>
    */
    @SerializedName("Snapshotter")
    @Expose
    private String Snapshotter;

    /**
    * <p>镜像缓存盘的动态容量区间</p>
    */
    @SerializedName("ImageCacheSizeRange")
    @Expose
    private ImageCacheSizeRange ImageCacheSizeRange;

    /**
    * <p>SnapshotId 对应的源盘容量</p><p>单位：GiB</p>
    */
    @SerializedName("SnapshotDiskSize")
    @Expose
    private Long SnapshotDiskSize;

    /**
    * <p>SnapshotId 对应的快照实际占用量</p><p>单位：MiB</p>
    */
    @SerializedName("SnapshotUsedSizeMiB")
    @Expose
    private Long SnapshotUsedSizeMiB;

    /**
     * Get <p>镜像缓存Id</p> 
     * @return ImageCacheId <p>镜像缓存Id</p>
     */
    public String getImageCacheId() {
        return this.ImageCacheId;
    }

    /**
     * Set <p>镜像缓存Id</p>
     * @param ImageCacheId <p>镜像缓存Id</p>
     */
    public void setImageCacheId(String ImageCacheId) {
        this.ImageCacheId = ImageCacheId;
    }

    /**
     * Get <p>镜像缓存名称</p> 
     * @return ImageCacheName <p>镜像缓存名称</p>
     */
    public String getImageCacheName() {
        return this.ImageCacheName;
    }

    /**
     * Set <p>镜像缓存名称</p>
     * @param ImageCacheName <p>镜像缓存名称</p>
     */
    public void setImageCacheName(String ImageCacheName) {
        this.ImageCacheName = ImageCacheName;
    }

    /**
     * Get <p>镜像缓存大小。单位：GiB</p> 
     * @return ImageCacheSize <p>镜像缓存大小。单位：GiB</p>
     */
    public Long getImageCacheSize() {
        return this.ImageCacheSize;
    }

    /**
     * Set <p>镜像缓存大小。单位：GiB</p>
     * @param ImageCacheSize <p>镜像缓存大小。单位：GiB</p>
     */
    public void setImageCacheSize(Long ImageCacheSize) {
        this.ImageCacheSize = ImageCacheSize;
    }

    /**
     * Get <p>镜像缓存包含的镜像列表</p> 
     * @return Images <p>镜像缓存包含的镜像列表</p>
     */
    public String [] getImages() {
        return this.Images;
    }

    /**
     * Set <p>镜像缓存包含的镜像列表</p>
     * @param Images <p>镜像缓存包含的镜像列表</p>
     */
    public void setImages(String [] Images) {
        this.Images = Images;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreationTime <p>创建时间</p>
     */
    public String getCreationTime() {
        return this.CreationTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreationTime <p>创建时间</p>
     */
    public void setCreationTime(String CreationTime) {
        this.CreationTime = CreationTime;
    }

    /**
     * Get <p>到期时间</p> 
     * @return ExpireDateTime <p>到期时间</p>
     */
    public String getExpireDateTime() {
        return this.ExpireDateTime;
    }

    /**
     * Set <p>到期时间</p>
     * @param ExpireDateTime <p>到期时间</p>
     */
    public void setExpireDateTime(String ExpireDateTime) {
        this.ExpireDateTime = ExpireDateTime;
    }

    /**
     * Get <p>镜像缓存事件信息</p> 
     * @return Events <p>镜像缓存事件信息</p>
     */
    public ImageCacheEvent [] getEvents() {
        return this.Events;
    }

    /**
     * Set <p>镜像缓存事件信息</p>
     * @param Events <p>镜像缓存事件信息</p>
     */
    public void setEvents(ImageCacheEvent [] Events) {
        this.Events = Events;
    }

    /**
     * Get <p>最新一次匹配到镜像缓存的时间</p> 
     * @return LastMatchedTime <p>最新一次匹配到镜像缓存的时间</p>
     */
    public String getLastMatchedTime() {
        return this.LastMatchedTime;
    }

    /**
     * Set <p>最新一次匹配到镜像缓存的时间</p>
     * @param LastMatchedTime <p>最新一次匹配到镜像缓存的时间</p>
     */
    public void setLastMatchedTime(String LastMatchedTime) {
        this.LastMatchedTime = LastMatchedTime;
    }

    /**
     * Get <p>镜像缓存对应的快照Id</p> 
     * @return SnapshotId <p>镜像缓存对应的快照Id</p>
     */
    public String getSnapshotId() {
        return this.SnapshotId;
    }

    /**
     * Set <p>镜像缓存对应的快照Id</p>
     * @param SnapshotId <p>镜像缓存对应的快照Id</p>
     */
    public void setSnapshotId(String SnapshotId) {
        this.SnapshotId = SnapshotId;
    }

    /**
     * Get <p>镜像缓存状态，可能取值：<br>Pending：创建中<br>Ready：创建完成<br>Failed：创建失败<br>Updating：更新中<br>UpdateFailed：更新失败<br>只有状态为Ready时，才能正常使用镜像缓存</p> 
     * @return Status <p>镜像缓存状态，可能取值：<br>Pending：创建中<br>Ready：创建完成<br>Failed：创建失败<br>Updating：更新中<br>UpdateFailed：更新失败<br>只有状态为Ready时，才能正常使用镜像缓存</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>镜像缓存状态，可能取值：<br>Pending：创建中<br>Ready：创建完成<br>Failed：创建失败<br>Updating：更新中<br>UpdateFailed：更新失败<br>只有状态为Ready时，才能正常使用镜像缓存</p>
     * @param Status <p>镜像缓存状态，可能取值：<br>Pending：创建中<br>Ready：创建完成<br>Failed：创建失败<br>Updating：更新中<br>UpdateFailed：更新失败<br>只有状态为Ready时，才能正常使用镜像缓存</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p> 
     * @return RetentionDays <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     */
    public Long getRetentionDays() {
        return this.RetentionDays;
    }

    /**
     * Set <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     * @param RetentionDays <p>镜像缓存保留时间天数，过期将会自动清理，默认为0，永不过期。</p>
     */
    public void setRetentionDays(Long RetentionDays) {
        this.RetentionDays = RetentionDays;
    }

    /**
     * Get <p>镜像拉取凭证</p> 
     * @return ImageRegistryCredentials <p>镜像拉取凭证</p>
     */
    public ImageRegistryCredential [] getImageRegistryCredentials() {
        return this.ImageRegistryCredentials;
    }

    /**
     * Set <p>镜像拉取凭证</p>
     * @param ImageRegistryCredentials <p>镜像拉取凭证</p>
     */
    public void setImageRegistryCredentials(ImageRegistryCredential [] ImageRegistryCredentials) {
        this.ImageRegistryCredentials = ImageRegistryCredentials;
    }

    /**
     * Get <p>腾讯云标签</p> 
     * @return Tags <p>腾讯云标签</p>
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>腾讯云标签</p>
     * @param Tags <p>腾讯云标签</p>
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>镜像缓存类型</p> 
     * @return ImageCacheType <p>镜像缓存类型</p>
     */
    public String getImageCacheType() {
        return this.ImageCacheType;
    }

    /**
     * Set <p>镜像缓存类型</p>
     * @param ImageCacheType <p>镜像缓存类型</p>
     */
    public void setImageCacheType(String ImageCacheType) {
        this.ImageCacheType = ImageCacheType;
    }

    /**
     * Get <p>镜像缓存所属snapshotter类型</p> 
     * @return Snapshotter <p>镜像缓存所属snapshotter类型</p>
     */
    public String getSnapshotter() {
        return this.Snapshotter;
    }

    /**
     * Set <p>镜像缓存所属snapshotter类型</p>
     * @param Snapshotter <p>镜像缓存所属snapshotter类型</p>
     */
    public void setSnapshotter(String Snapshotter) {
        this.Snapshotter = Snapshotter;
    }

    /**
     * Get <p>镜像缓存盘的动态容量区间</p> 
     * @return ImageCacheSizeRange <p>镜像缓存盘的动态容量区间</p>
     */
    public ImageCacheSizeRange getImageCacheSizeRange() {
        return this.ImageCacheSizeRange;
    }

    /**
     * Set <p>镜像缓存盘的动态容量区间</p>
     * @param ImageCacheSizeRange <p>镜像缓存盘的动态容量区间</p>
     */
    public void setImageCacheSizeRange(ImageCacheSizeRange ImageCacheSizeRange) {
        this.ImageCacheSizeRange = ImageCacheSizeRange;
    }

    /**
     * Get <p>SnapshotId 对应的源盘容量</p><p>单位：GiB</p> 
     * @return SnapshotDiskSize <p>SnapshotId 对应的源盘容量</p><p>单位：GiB</p>
     */
    public Long getSnapshotDiskSize() {
        return this.SnapshotDiskSize;
    }

    /**
     * Set <p>SnapshotId 对应的源盘容量</p><p>单位：GiB</p>
     * @param SnapshotDiskSize <p>SnapshotId 对应的源盘容量</p><p>单位：GiB</p>
     */
    public void setSnapshotDiskSize(Long SnapshotDiskSize) {
        this.SnapshotDiskSize = SnapshotDiskSize;
    }

    /**
     * Get <p>SnapshotId 对应的快照实际占用量</p><p>单位：MiB</p> 
     * @return SnapshotUsedSizeMiB <p>SnapshotId 对应的快照实际占用量</p><p>单位：MiB</p>
     */
    public Long getSnapshotUsedSizeMiB() {
        return this.SnapshotUsedSizeMiB;
    }

    /**
     * Set <p>SnapshotId 对应的快照实际占用量</p><p>单位：MiB</p>
     * @param SnapshotUsedSizeMiB <p>SnapshotId 对应的快照实际占用量</p><p>单位：MiB</p>
     */
    public void setSnapshotUsedSizeMiB(Long SnapshotUsedSizeMiB) {
        this.SnapshotUsedSizeMiB = SnapshotUsedSizeMiB;
    }

    public ImageCache() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ImageCache(ImageCache source) {
        if (source.ImageCacheId != null) {
            this.ImageCacheId = new String(source.ImageCacheId);
        }
        if (source.ImageCacheName != null) {
            this.ImageCacheName = new String(source.ImageCacheName);
        }
        if (source.ImageCacheSize != null) {
            this.ImageCacheSize = new Long(source.ImageCacheSize);
        }
        if (source.Images != null) {
            this.Images = new String[source.Images.length];
            for (int i = 0; i < source.Images.length; i++) {
                this.Images[i] = new String(source.Images[i]);
            }
        }
        if (source.CreationTime != null) {
            this.CreationTime = new String(source.CreationTime);
        }
        if (source.ExpireDateTime != null) {
            this.ExpireDateTime = new String(source.ExpireDateTime);
        }
        if (source.Events != null) {
            this.Events = new ImageCacheEvent[source.Events.length];
            for (int i = 0; i < source.Events.length; i++) {
                this.Events[i] = new ImageCacheEvent(source.Events[i]);
            }
        }
        if (source.LastMatchedTime != null) {
            this.LastMatchedTime = new String(source.LastMatchedTime);
        }
        if (source.SnapshotId != null) {
            this.SnapshotId = new String(source.SnapshotId);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.RetentionDays != null) {
            this.RetentionDays = new Long(source.RetentionDays);
        }
        if (source.ImageRegistryCredentials != null) {
            this.ImageRegistryCredentials = new ImageRegistryCredential[source.ImageRegistryCredentials.length];
            for (int i = 0; i < source.ImageRegistryCredentials.length; i++) {
                this.ImageRegistryCredentials[i] = new ImageRegistryCredential(source.ImageRegistryCredentials[i]);
            }
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ImageCacheType != null) {
            this.ImageCacheType = new String(source.ImageCacheType);
        }
        if (source.Snapshotter != null) {
            this.Snapshotter = new String(source.Snapshotter);
        }
        if (source.ImageCacheSizeRange != null) {
            this.ImageCacheSizeRange = new ImageCacheSizeRange(source.ImageCacheSizeRange);
        }
        if (source.SnapshotDiskSize != null) {
            this.SnapshotDiskSize = new Long(source.SnapshotDiskSize);
        }
        if (source.SnapshotUsedSizeMiB != null) {
            this.SnapshotUsedSizeMiB = new Long(source.SnapshotUsedSizeMiB);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImageCacheId", this.ImageCacheId);
        this.setParamSimple(map, prefix + "ImageCacheName", this.ImageCacheName);
        this.setParamSimple(map, prefix + "ImageCacheSize", this.ImageCacheSize);
        this.setParamArraySimple(map, prefix + "Images.", this.Images);
        this.setParamSimple(map, prefix + "CreationTime", this.CreationTime);
        this.setParamSimple(map, prefix + "ExpireDateTime", this.ExpireDateTime);
        this.setParamArrayObj(map, prefix + "Events.", this.Events);
        this.setParamSimple(map, prefix + "LastMatchedTime", this.LastMatchedTime);
        this.setParamSimple(map, prefix + "SnapshotId", this.SnapshotId);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "RetentionDays", this.RetentionDays);
        this.setParamArrayObj(map, prefix + "ImageRegistryCredentials.", this.ImageRegistryCredentials);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "ImageCacheType", this.ImageCacheType);
        this.setParamSimple(map, prefix + "Snapshotter", this.Snapshotter);
        this.setParamObj(map, prefix + "ImageCacheSizeRange.", this.ImageCacheSizeRange);
        this.setParamSimple(map, prefix + "SnapshotDiskSize", this.SnapshotDiskSize);
        this.setParamSimple(map, prefix + "SnapshotUsedSizeMiB", this.SnapshotUsedSizeMiB);

    }
}

