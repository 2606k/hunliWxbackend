package com.example.wx.controller.wx_hl;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.wx.common.R;
import com.example.wx.entity.wx_hl.WeddingStory;
import com.example.wx.service.wx_hl.WeddingStoryService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wedding/story")
public class WeddingStoryController {
    private final WeddingStoryService storyService;

    public WeddingStoryController(WeddingStoryService storyService) {
        this.storyService = storyService;
    }

    // 新增
    @PostMapping("/add")
    public R<WeddingStory> saveStory(@RequestBody WeddingStory story) {
        return storyService.save(story)
                ? R.ok(story)
                : R.error("保存失败");
    }

    // 删除故事
    @DeleteMapping("/{id}")
    public R<Void> deleteStory(@PathVariable Long id) {
        return storyService.removeById(id) 
                ? R.ok(null) 
                : R.error("删除失败");
    }

    // 分页查询（时间轴排序）
    @GetMapping("/list")
    public R<Page<WeddingStory>> pageStory(
            @RequestParam("pageNum") Integer pageNum,
            @RequestParam("pageSize") Integer pageSize) {
        Page<WeddingStory> page = storyService.page(new Page<>(pageNum, pageSize));
        return R.ok(page);
    }
}