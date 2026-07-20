import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CourseCard } from '../course-card/course-card';

@Component({
  selector: 'app-course-list',
  standalone: true,
  imports: [CommonModule, CourseCard],
  templateUrl: './course-list.html',
  styleUrl: './course-list.css'
})
export class CourseList implements OnInit {
  isLoading = true;

  courses = [
    { id: 1, name: 'Angular Basics', code: 'NG101', credits: 3, gradeStatus: 'passed', enrolled: true },
    { id: 2, name: 'TypeScript Deep Dive', code: 'TS201', credits: 4, gradeStatus: 'failed', enrolled: false },
    { id: 3, name: 'RxJS Fundamentals', code: 'RX301', credits: 3, gradeStatus: 'pending', enrolled: true },
    { id: 4, name: 'State Management with NgRx', code: 'NGRX401', credits: 4, gradeStatus: 'passed', enrolled: false },
    { id: 5, name: 'Testing Angular Apps', code: 'TEST501', credits: 2, gradeStatus: 'pending', enrolled: true }
  ];

  selectedCourseId?: number;

  ngOnInit(): void {
    setTimeout(() => {
      this.isLoading = false;
    }, 1500);
  }

  // trackByCourseId returns a unique id (course.id) instead of the array index.
  // Without trackBy, Angular destroys and recreates every DOM node when the
  // courses array reference changes, even if only one item actually changed.
  // With trackBy, Angular matches items by id and only re-renders the ones
  // that changed, which is much cheaper for large lists.
  trackByCourseId(index: number, course: any): number {
    return course.id;
  }

  onEnroll(courseId: number) {
    console.log('Enrolling in course: ' + courseId);
    this.selectedCourseId = courseId;
  }
}